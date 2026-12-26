package com.atropellalo.game.weapon;

import com.atropellalo.game.config.GameConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WeaponTypeTest {

    @Test
    void lasDescripcionesDicenLoQueHacenLasArmas() {
        String shotgun = WeaponType.SHOTGUN.getDescription();
        String sniper = WeaponType.SNIPER_RAILGUN.getDescription();
        String grenade = WeaponType.GRENADE_LAUNCHER.getDescription();

        assertTrue(shotgun.contains(GameConfig.SHOTGUN_PROJECTILE_COUNT + " proyectiles"), shotgun);
        assertTrue(sniper.contains(GameConfig.SNIPER_PENETRATION + " enemigos"), sniper);
        assertFalse(grenade.contains("aleatorio"), grenade);
    }
}
