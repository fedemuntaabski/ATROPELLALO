package com.atropellalo.game.enemy;

import com.atropellalo.game.entity.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class BossContactTest {

    private static final float STEP = 1 / 60f;

    @Test
    void elAplastadorNoMataEnMenosDeTresSegundosAUnJugadorConLaVidaLlena() {
        EnemyManager enemies = new EnemyManager();
        BruiserBoss boss = new BruiserBoss(1400, 700);
        boss.setDamageCallback(enemies);

        assertSurvivesContact(enemies, boss);
    }

    @Test
    void elInfectadorNoMataEnMenosDeTresSegundosAUnJugadorConLaVidaLlena() {
        EnemyManager enemies = new EnemyManager();
        InfectorBoss boss = new InfectorBoss(1250, 700);
        boss.setDamageCallback(enemies);

        assertSurvivesContact(enemies, boss);
    }

    /**
     * Deja que el jefe llegue solo (con su embestida o sus pozas) y, desde el primer golpe,
     * lo mantiene encima del jugador durante tres segundos.
     */
    private void assertSurvivesContact(EnemyManager enemies, Enemy boss) {
        Player player = new Player(1000, 700);
        enemies.setPlayer(player);
        enemies.setSpawnEnabled(false);
        enemies.getEnemies().add(boss);

        for (int frame = 0; player.getHealth() == player.getMaxHealth(); frame++) {
            assertTrue(frame < 60 * 30, "el jefe nunca llegó al jugador");
            enemies.update(STEP, player.getCenterX(), player.getCenterY());
        }
        for (float time = 0; time < 3; time += STEP) {
            boss.setPosition(player.getCenterX() - boss.getSize() / 2f, player.getCenterY() - boss.getSize() / 2f);
            enemies.update(STEP, player.getCenterX(), player.getCenterY());
            assertTrue(player.isAlive(), boss.getType() + " mató al jugador a los " + time + " s de contacto");
        }
    }
}
