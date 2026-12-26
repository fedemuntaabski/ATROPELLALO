package com.atropellalo.game.upgrade;

import com.atropellalo.game.entity.Player;
import com.atropellalo.game.weapon.Weapon;
import com.atropellalo.game.weapon.WeaponManager;
import com.atropellalo.game.weapon.WeaponType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Lo que dice cada tarjeta tiene que ser lo que la mejora hace. */
class UpgradeCardTest {

    private final UpgradeManager upgrades = new UpgradeManager();
    private final Player player = new Player(500, 500);

    @Test
    void laTarjetaDeDanoDiceCuantoSube() {
        WeaponManager weapons = new WeaponManager();
        Weapon pistol = weapons.getWeapon(WeaponType.PISTOL);
        float before = pistol.getDamage();
        UpgradeOption card = card(weapons, UpgradeType.WEAPON_DAMAGE, WeaponType.PISTOL);

        upgrades.applyUpgrade(card, player, weapons);

        assertSays(card, pistol.getDamage() / before);
    }

    @Test
    void laTarjetaDeCadenciaDiceCuantosDisparosMasHay() {
        WeaponManager weapons = new WeaponManager();
        Weapon pistol = weapons.getWeapon(WeaponType.PISTOL);
        float before = pistol.getFireRate();
        UpgradeOption card = card(weapons, UpgradeType.WEAPON_FIRE_RATE, WeaponType.PISTOL);

        upgrades.applyUpgrade(card, player, weapons);

        // getFireRate() es la espera entre disparos: la cadencia es su inversa
        assertSays(card, before / pistol.getFireRate());
    }

    @Test
    void laTarjetaDelRadioDeLaGranadaDiceCuantoCrece() {
        WeaponManager weapons = new WeaponManager();
        weapons.addWeapon(WeaponType.GRENADE_LAUNCHER);
        Weapon launcher = weapons.getWeapon(WeaponType.GRENADE_LAUNCHER);
        float before = launcher.getImpactArea();
        UpgradeOption card = card(weapons, UpgradeType.WEAPON_IMPACT_AREA, WeaponType.GRENADE_LAUNCHER);

        upgrades.applyUpgrade(card, player, weapons);

        assertSays(card, launcher.getImpactArea() / before);
    }

    @Test
    void laMejoraDeAreaDelLanzallamasAlargaLaLlamaLoQueDiceLaTarjeta() {
        WeaponManager weapons = new WeaponManager();
        weapons.addWeapon(WeaponType.FLAMETHROWER);
        Weapon flamethrower = weapons.getWeapon(WeaponType.FLAMETHROWER);
        float before = flamethrower.getRange();
        UpgradeOption card = card(weapons, UpgradeType.WEAPON_IMPACT_AREA, WeaponType.FLAMETHROWER);

        upgrades.applyUpgrade(card, player, weapons);

        assertTrue(flamethrower.getRange() > before, "la llama no creció");
        assertSays(card, flamethrower.getRange() / before);
    }

    @Test
    void mejorarLaCadenciaRindeTantoComoMejorarElDano() {
        WeaponManager weapons = new WeaponManager();
        Weapon pistol = weapons.getWeapon(WeaponType.PISTOL);
        float damage = pistol.getDamage();
        float delay = pistol.getFireRate();

        upgrades.applyUpgrade(card(weapons, UpgradeType.WEAPON_DAMAGE, WeaponType.PISTOL), player, weapons);
        upgrades.applyUpgrade(card(weapons, UpgradeType.WEAPON_FIRE_RATE, WeaponType.PISTOL), player, weapons);

        float damageGain = pistol.getDamage() / damage;
        float rateGain = delay / pistol.getFireRate();
        assertTrue(rateGain >= damageGain - 0.005f, "daño x" + damageGain + ", cadencia x" + rateGain);
    }

    private void assertSays(UpgradeOption card, float ratio) {
        String percentage = Math.round((ratio - 1) * 100) + "%";
        assertTrue(card.getDescription().contains(percentage),
                card.getDescription() + " pero la mejora es del " + percentage);
    }

    /** Las opciones salen al azar: se piden hasta que aparece la buscada. */
    private UpgradeOption card(WeaponManager weapons, UpgradeType type, WeaponType weapon) {
        for (int attempt = 0; attempt < 500; attempt++) {
            for (UpgradeOption option : upgrades.generateOptions(player, weapons)) {
                if (option.getType() == type && option.getWeaponType() == weapon) {
                    return option;
                }
            }
        }
        throw new AssertionError("nunca se ofreció " + type + " de " + weapon);
    }
}
