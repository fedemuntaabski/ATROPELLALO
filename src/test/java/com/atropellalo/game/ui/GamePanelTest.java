package com.atropellalo.game.ui;

import com.atropellalo.game.effect.VisualEffectManager;
import com.atropellalo.game.enemy.SlowZombie;
import com.atropellalo.game.loot.XPOrbRarity;
import com.atropellalo.game.sound.FakeAudio;
import com.atropellalo.game.sound.SoundManager;
import com.atropellalo.game.weapon.WeaponType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.SwingUtilities;
import java.awt.Dimension;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GamePanelTest {

    private GamePanel panel;

    @BeforeAll
    static void silenceAudio() {
        SoundManager.getInstance().setSoundEnabled(false);
    }

    @BeforeEach
    void createPanel() throws Exception {
        onEdt(() -> {
            panel = new GamePanel();
            panel.getEnemyManager().setSpawnEnabled(false);
        });
    }

    @AfterEach
    void stopLoop() throws Exception {
        onEdt(panel::stopGameLoop);
    }

    @Test
    void unaPartidaNuevaNoHeredaEfectosDeLaAnterior() throws Exception {
        onEdt(() -> {
            VisualEffectManager.getInstance().createExplosion(100, 100, 50);

            new GamePanel(); // así empieza otra partida desde el menú principal

            assertEquals(0, VisualEffectManager.getInstance().getActiveEffectCount());
        });
    }

    @Test
    void elAreaDeJuegoPideMedir1280x720() {
        assertEquals(new Dimension(1280, 720), panel.getPreferredSize());
    }

    @Test
    void laLogicaCorreEnElMismoHiloQueElDibujo() throws Exception {
        CompletableFuture<Boolean> updatedOnEventThread = new CompletableFuture<>();
        onEdt(() -> {
            panel.getEnemyManager().getEnemies().add(new SlowZombie(0, 0) {
                @Override
                public void update(float deltaTime, float playerX, float playerY) {
                    updatedOnEventThread.complete(SwingUtilities.isEventDispatchThread());
                }
            });
            panel.startGameLoop();
        });

        assertTrue(updatedOnEventThread.get(5, TimeUnit.SECONDS));
    }

    @Test
    void alReiniciarDesdeLaPausaNoQuedaElMenuAnterior() throws Exception {
        onEdt(() -> {
            for (int restart = 0; restart < 2; restart++) {
                press(KeyEvent.VK_ESCAPE);
                press(KeyEvent.VK_RIGHT);
                press(KeyEvent.VK_ENTER);
            }
            Object newGame = panel.getEnemyManager();

            clickWhereRestartButtonWas();

            assertSame(newGame, panel.getEnemyManager());
            assertEquals(1, pauseMenus(panel.getMouseListeners()));
            assertEquals(1, pauseMenus(panel.getMouseMotionListeners()));
            assertEquals(1, pauseMenus(panel.getMouseWheelListeners()));
        });
    }

    @Test
    void cadaNivelGanadoPermiteElegirUnaMejora() throws Exception {
        onEdt(() -> {
            for (int level = 0; level < 2; level++) {
                panel.getPlayer().addXP(panel.getPlayer().getXpToNextLevel() - panel.getPlayer().getCurrentXP());
            }

            press(KeyEvent.VK_ENTER);
            assertTrue(panel.isPaused(), "falta elegir la segunda mejora");

            press(KeyEvent.VK_ENTER);
            assertFalse(panel.isPaused());
        });
    }

    @Test
    void elCuadroEnQueSeSubeDeNivelNoSigueSimulando() throws Exception {
        onEdt(() -> {
            AtomicBoolean enemyMoved = new AtomicBoolean();
            panel.getEnemyManager().getEnemies().add(new SlowZombie(0, 0) {
                @Override
                public void update(float deltaTime, float playerX, float playerY) {
                    enemyMoved.set(true);
                }
            });
            panel.getLootManager().spawnXPOrb(panel.getPlayer().getCenterX(), panel.getPlayer().getCenterY(),
                    1000, XPOrbRarity.NORMAL);

            panel.update(0.016f);

            assertTrue(panel.isPaused());
            assertFalse(enemyMoved.get());
        });
    }

    @Test
    void unaDemoraNoHaceSaltarElJuego() throws Exception {
        onEdt(() -> {
            holdDown(KeyEvent.VK_D);
            float before = panel.getPlayer().getX();

            panel.update(2.0f);

            float longestStep = panel.getPlayer().getSpeed() * 0.05f;
            assertEquals(before + longestStep, panel.getPlayer().getX(), 0.001);
        });
    }

    @Test
    void alPerderElFocoSeSueltanLasTeclas() throws Exception {
        onEdt(() -> {
            holdDown(KeyEvent.VK_D);

            for (FocusListener listener : panel.getFocusListeners()) {
                listener.focusLost(new FocusEvent(panel, FocusEvent.FOCUS_LOST));
            }

            assertTruckStaysStill();
        });
    }

    @Test
    void alAbrirLasOpcionesSeSueltanLasTeclas() throws Exception {
        onEdt(() -> {
            holdDown(KeyEvent.VK_D);
            press(KeyEvent.VK_ESCAPE);
            press(KeyEvent.VK_DOWN);
            press(KeyEvent.VK_ENTER); // Opciones: otro panel pasa a recibir el teclado

            panel.reopenPauseMenu();
            press(KeyEvent.VK_ESCAPE);

            assertTruckStaysStill();
        });
    }

    @Test
    void alMorirSeDetienenLosSonidosEnBucle() throws Exception {
        onEdt(() -> {
            try (FakeAudio audio = new FakeAudio()) {
                SoundManager sound = audio.sound();
                sound.startWeaponLoop(WeaponType.FLAMETHROWER);
                panel.getEnemyManager().getEnemies().add(new SlowZombie(0, 0) {
                    @Override
                    public void update(float deltaTime, float playerX, float playerY) {
                        panel.getPlayer().damage(10_000);
                    }
                });

                panel.update(0.016f); // muere
                panel.update(0.016f);

                assertFalse(sound.isLooping(WeaponType.FLAMETHROWER));
            }
        });
    }

    // El evento llega a todos los listeners del panel, como lo entrega Swing
    private void holdDown(int keyCode) {
        KeyEvent event = new KeyEvent(panel, KeyEvent.KEY_PRESSED, 0, 0, keyCode, KeyEvent.CHAR_UNDEFINED);
        for (KeyListener listener : panel.getKeyListeners()) {
            listener.keyPressed(event);
        }
    }

    private void assertTruckStaysStill() {
        float before = panel.getPlayer().getX();
        panel.update(0.05f);
        assertEquals(before, panel.getPlayer().getX());
    }

    private void press(int keyCode) {
        panel.keyPressed(new KeyEvent(panel, KeyEvent.KEY_PRESSED, 0, 0, keyCode, KeyEvent.CHAR_UNDEFINED));
    }

    private void clickWhereRestartButtonWas() {
        panel.dispatchEvent(new MouseEvent(panel, MouseEvent.MOUSE_CLICKED, 0, 0,
                772, 525, 1, false, MouseEvent.BUTTON1));
    }

    private static long pauseMenus(Object[] listeners) {
        return Arrays.stream(listeners).filter(PauseMenu.class::isInstance).count();
    }

    private static void onEdt(Runnable action) throws Exception {
        SwingUtilities.invokeAndWait(action);
    }
}
