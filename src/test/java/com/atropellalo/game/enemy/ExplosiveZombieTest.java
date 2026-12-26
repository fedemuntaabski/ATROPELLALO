package com.atropellalo.game.enemy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class ExplosiveZombieTest {

    @Test
    void alExplotarDejaDeEstarVivoEnElActo() {
        ExplosiveZombie zombie = new ExplosiveZombie(500, 500);

        zombie.takeDamage(zombie.getMaxHealth());

        // Las armas y el daño por contacto solo miran isAlive()
        assertFalse(zombie.isAlive());
    }
}
