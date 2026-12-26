package com.atropellalo.game.upgrade;

import com.atropellalo.game.entity.Player;
import com.atropellalo.game.weapon.WeaponManager;
import com.atropellalo.game.weapon.WeaponType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UpgradeManagerTest {

    @Test
    void cadaMejoraDeUnArmaLeSubeElNivel() {
        UpgradeManager upgrades = new UpgradeManager();
        Player player = new Player(500, 500);
        WeaponManager weapons = new WeaponManager();

        upgrades.applyUpgrade(option(UpgradeType.WEAPON_DAMAGE), player, weapons);
        upgrades.applyUpgrade(option(UpgradeType.WEAPON_FIRE_RATE), player, weapons);

        assertEquals(3, weapons.getWeapon(WeaponType.PISTOL).getLevel());
    }

    private static UpgradeOption option(UpgradeType type) {
        return new UpgradeOption(type, "título", "descripción", WeaponType.PISTOL);
    }
}
