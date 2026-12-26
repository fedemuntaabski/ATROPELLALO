package com.atropellalo.game.enemy;

import com.atropellalo.game.config.GameConfig;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class EnemyManagerTest {

    private static final int DRAWS = 200_000;

    @Test
    void alReventarElPortadorSumaSusZombisSinRomperElRecorrido() {
        EnemyManager manager = new EnemyManager();
        manager.setSpawnEnabled(false);
        BroodCarrier carrier = new BroodCarrier(500, 500);
        carrier.setCallback(manager);
        manager.getEnemies().add(carrier);
        manager.getEnemies().add(new SlowZombie(900, 900));
        carrier.takeDamage(carrier.getMaxHealth());

        for (int frame = 0; frame < 20; frame++) {
            manager.update(0.05f, 100, 100);
        }

        assertFalse(manager.getEnemies().contains(carrier));
        assertEquals(1 + GameConfig.BROOD_CARRIER_SPAWN_COUNT, manager.getEnemyCount());
    }

    @Test
    void enUnaOleadaAltaCadaTipoSaleSegunSuPeso() {
        Map<EnemyType, Integer> weights = new EnumMap<>(EnemyType.class);
        weights.put(EnemyType.FAST, GameConfig.FAST_ZOMBIE_SPAWN_CHANCE);
        weights.put(EnemyType.SLOW, GameConfig.SLOW_ZOMBIE_SPAWN_CHANCE);
        weights.put(EnemyType.EXPLOSIVE, GameConfig.EXPLOSIVE_ZOMBIE_SPAWN_CHANCE);
        weights.put(EnemyType.SPITTER, GameConfig.SPITTER_ZOMBIE_SPAWN_CHANCE);
        weights.put(EnemyType.BUFFER, GameConfig.BUFFER_ZOMBIE_SPAWN_CHANCE);
        weights.put(EnemyType.BROOD_CARRIER, GameConfig.BROOD_CARRIER_SPAWN_CHANCE);

        assertFrequenciesMatch(30, weights);
    }

    @Test
    void enLaPrimeraOleadaSoloSeSorteanLosTresTiposBasicos() {
        Map<EnemyType, Integer> weights = new EnumMap<>(EnemyType.class);
        weights.put(EnemyType.FAST, GameConfig.FAST_ZOMBIE_SPAWN_CHANCE);
        weights.put(EnemyType.SLOW, GameConfig.SLOW_ZOMBIE_SPAWN_CHANCE);
        weights.put(EnemyType.EXPLOSIVE, GameConfig.EXPLOSIVE_ZOMBIE_SPAWN_CHANCE);

        assertFrequenciesMatch(1, weights);
    }

    private static void assertFrequenciesMatch(int wave, Map<EnemyType, Integer> weights) {
        EnemyManager manager = new EnemyManager(new Random(42));
        Map<EnemyType, Integer> counts = new EnumMap<>(EnemyType.class);
        for (int i = 0; i < DRAWS; i++) {
            counts.merge(manager.getRandomEnemyType(wave), 1, Integer::sum);
        }

        int total = weights.values().stream().mapToInt(Integer::intValue).sum();
        for (EnemyType type : EnemyType.values()) {
            double expected = weights.getOrDefault(type, 0) / (double) total;
            double actual = counts.getOrDefault(type, 0) / (double) DRAWS;
            assertEquals(expected, actual, 0.005, "frecuencia de " + type + " en la oleada " + wave);
        }
    }
}
