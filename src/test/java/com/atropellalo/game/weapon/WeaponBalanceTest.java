package com.atropellalo.game.weapon;

import com.atropellalo.game.config.GameConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class WeaponBalanceTest {

    @Test
    void laAmetralladoraNoEsPeorQueLaPistolaEnTodo() {
        float pistolDps = GameConfig.PISTOL_DAMAGE / GameConfig.PISTOL_FIRE_DELAY;
        float machineGunDps = GameConfig.LMG_DAMAGE / GameConfig.LMG_FIRE_DELAY;

        assertTrue(machineGunDps > pistolDps || GameConfig.LMG_RANGE > GameConfig.PISTOL_RANGE,
                "ametralladora " + machineGunDps + " de daño por segundo, pistola " + pistolDps);
    }
}
