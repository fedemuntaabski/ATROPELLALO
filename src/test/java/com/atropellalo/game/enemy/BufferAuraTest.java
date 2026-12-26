package com.atropellalo.game.enemy;

import com.atropellalo.game.config.GameConfig;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BufferAuraTest {

    private final EnemyManager manager = new EnemyManager();
    private final SlowZombie ally = new SlowZombie(540, 500);
    private final float baseSpeed = ally.getSpeed();
    private final float baseDamage = ally.getDamage();

    @Test
    void elAuraAumentaVelocidadYDañoSinAcumularse() {
        addBuffer(500, 500);
        addBuffer(520, 520);
        manager.getEnemies().add(ally);

        run(2);

        assertEquals(baseSpeed * (1 + GameConfig.BUFFER_SPEED_BONUS), ally.getSpeed(), 0.001);
        assertEquals(baseDamage * (1 + GameConfig.BUFFER_DAMAGE_BONUS), ally.getDamage(), 0.001);
    }

    @Test
    void alTerminarElAumentoVuelvenLosValoresOriginales() {
        BufferZombie buffer = addBuffer(500, 500);
        manager.getEnemies().add(ally);
        run(1);

        buffer.takeDamage(buffer.getMaxHealth());
        run(GameConfig.BUFFER_BUFF_DURATION + 0.5f);

        assertEquals(baseSpeed, ally.getSpeed(), 0.001);
        assertEquals(baseDamage, ally.getDamage(), 0.001);
    }

    @Test
    void elAumentoAlcanzaAlEscupitajoDelEscupidor() {
        SpitterZombie spitter = new SpitterZombie(500, 500);
        List<SpitterZombie.AcidProjectile> shots = new ArrayList<>();
        spitter.setCallback(shots::add);
        spitter.applyBuff(0.2f, 0.15f, 30);

        for (int frame = 0; frame < 120; frame++) {
            spitter.update(0.05f, spitter.getCenterX() + 200, spitter.getCenterY());
        }

        assertEquals(GameConfig.SPITTER_PROJECTILE_DAMAGE * 1.15f, shots.get(0).damage, 0.001);
    }

    @Test
    void elAumentoAlcanzaALaExplosion() {
        ExplosiveZombie explosive = new ExplosiveZombie(500, 500);
        List<Float> damage = new ArrayList<>();
        explosive.setExplosionContext(new ArrayList<>(), damage::add);
        explosive.updatePlayerPosition(explosive.getCenterX(), explosive.getCenterY());
        explosive.applyBuff(0.2f, 0.15f, 30);

        explosive.takeDamage(explosive.getMaxHealth());

        assertEquals(GameConfig.EXPLOSIVE_ZOMBIE_EXPLOSION_DAMAGE * 1.15f, damage.get(0), 0.001);
    }

    private BufferZombie addBuffer(float x, float y) {
        manager.setSpawnEnabled(false);
        BufferZombie buffer = new BufferZombie(x, y);
        buffer.setEnemyList(manager.getEnemies());
        manager.getEnemies().add(buffer);
        return buffer;
    }

    private void run(float seconds) {
        for (float time = 0; time < seconds; time += 0.05f) {
            // El jugador sobre el aliado: el grupo se queda junto
            manager.update(0.05f, ally.getCenterX(), ally.getCenterY());
        }
    }
}
