package com.atropellalo.game.ui;

import com.atropellalo.game.enemy.SlowZombie;
import com.atropellalo.game.sound.SoundManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.SwingUtilities;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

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

    private static void onEdt(Runnable action) throws Exception {
        SwingUtilities.invokeAndWait(action);
    }
}
