package com.atropellalo.game.enemy;

import com.atropellalo.game.config.GameConfig;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BossTest {

    @Test
    void elAplastadorAvanzaEnLineaRectaDesdeSuCentro() {
        BruiserBoss boss = new BruiserBoss(500, 500);

        boss.update(0.05f, boss.getCenterX() + 400, boss.getCenterY());

        assertTrue(boss.getX() > 500);
        assertEquals(500, boss.getY(), 0.001);
    }

    @Test
    void elInfectadorAvanzaEnLineaRectaDesdeSuCentro() {
        InfectorBoss boss = new InfectorBoss(500, 500);

        boss.update(0.05f, boss.getCenterX() + 400, boss.getCenterY());

        assertTrue(boss.getX() > 500);
        assertEquals(500, boss.getY(), 0.001);
    }

    @Test
    void laNubeToxicaSeMideDesdeElCentroDelInfectador() {
        InfectorBoss boss = new InfectorBoss(500, 500);
        AtomicBoolean damaged = new AtomicBoolean();
        boss.setDamageCallback(damage -> damaged.set(true));
        // A menos de un radio del centro, pero a más de un radio de la esquina
        float playerX = boss.getCenterX() + 90;
        float playerY = boss.getCenterY() + 30;

        for (int frame = 0; frame < 20; frame++) {
            boss.setPosition(500, 500); // quieto, para medir solo la distancia
            boss.update(0.05f, playerX, playerY);
        }

        assertTrue(damaged.get());
    }

    @Test
    void laBarraDeVidaDelAplastadorQuedaSobreElSprite() {
        assertHealthBarAbove(new BruiserBoss(500, 500), new Color(180, 20, 20));
    }

    @Test
    void laBarraDeVidaDelInfectadorQuedaSobreElSprite() {
        assertHealthBarAbove(new InfectorBoss(500, 500), new Color(80, 180, 40));
    }

    @Test
    void elAplastadorNoSaleDelMapaAlEmbestir() {
        BruiserBoss boss = new BruiserBoss(900, 500);
        float minX = boss.getX();

        // Camina 3 s hasta que puede embestir, y la embestida pasa de largo
        for (int frame = 0; frame < 120; frame++) {
            boss.update(0.05f, 100, boss.getCenterY());
            minX = Math.min(minX, boss.getX());
        }

        assertTrue(minX >= 0, "llegó a x = " + minX);
    }

    @Test
    void elInfectadorQueApareceEnElBordeQuedaDentroDelMapa() {
        InfectorBoss boss = new InfectorBoss(GameConfig.WORLD_WIDTH - 10, GameConfig.WORLD_HEIGHT - 10);

        boss.update(0.05f, 100, 100);

        assertTrue(boss.getX() <= GameConfig.WORLD_WIDTH - boss.getSize());
        assertTrue(boss.getY() <= GameConfig.WORLD_HEIGHT - boss.getSize());
    }

    @Test
    void losJefesVuelvenADañarPorContactoDespuesDelEnfriamiento() {
        for (Enemy boss : new Enemy[] {new BruiserBoss(500, 500), new InfectorBoss(500, 500)}) {
            boss.resetDamageCooldown();

            for (float time = 0; time < GameConfig.ENEMY_DAMAGE_COOLDOWN + 0.2f; time += 0.05f) {
                boss.update(0.05f, 2000, 1500);
            }

            assertTrue(boss.canDamage(), boss.getType() + " no volvió a poder dañar");
        }
    }

    private static void assertHealthBarAbove(Enemy boss, Color barColor) {
        BufferedImage canvas = new BufferedImage(1200, 1200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = canvas.createGraphics();
        boss.render(g2d);
        g2d.dispose();

        // Centrada en el jefe y por encima de su esquina superior, a la altura que sea
        int column = (int) boss.getCenterX();
        for (int row = 0; row < (int) boss.getY(); row++) {
            if (canvas.getRGB(column, row) == barColor.getRGB()) {
                return;
            }
        }
        fail("no hay barra sobre " + boss.getType());
    }
}
