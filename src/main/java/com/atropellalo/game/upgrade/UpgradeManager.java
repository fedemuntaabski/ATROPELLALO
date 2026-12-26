package com.atropellalo.game.upgrade;

import com.atropellalo.game.config.GameConfig;
import com.atropellalo.game.entity.Player;
import com.atropellalo.game.weapon.Flamethrower;
import com.atropellalo.game.weapon.Weapon;
import com.atropellalo.game.weapon.WeaponManager;
import com.atropellalo.game.weapon.WeaponType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Gestiona la generación y aplicación de mejoras.
 * Genera opciones aleatorias basadas en el estado actual del jugador.
 */
public class UpgradeManager {
    
    private final Random random;
    
    public UpgradeManager() {
        this.random = new Random();
    }
    
    /**
     * Genera 3 opciones de mejora aleatorias.
     * Las opciones se basan en el estado actual del jugador y sus armas.
     * @param player Jugador
     * @param weaponManager Gestor de armas
     * @return Lista de 3 opciones de mejora
     */
    public List<UpgradeOption> generateOptions(Player player, WeaponManager weaponManager) {
        List<UpgradeOption> allOptions = new ArrayList<>();
        
        // Añadir mejoras de vehículo
        allOptions.addAll(generateVehicleUpgrades());
        
        // Añadir nuevas armas (si puede obtener más)
        if (weaponManager.canAddWeapon()) {
            allOptions.addAll(generateNewWeaponOptions(weaponManager));
        }
        
        // Añadir mejoras de armas existentes
        allOptions.addAll(generateWeaponUpgrades(weaponManager));
        
        // Mezclar y seleccionar 3
        Collections.shuffle(allOptions, random);
        
        // Si hay menos de 3 opciones, duplicar algunas
        while (allOptions.size() < 3) {
            allOptions.addAll(generateVehicleUpgrades());
        }
        
        return allOptions.subList(0, Math.min(3, allOptions.size()));
    }
    
    /**
     * Genera opciones de mejora del vehículo.
     */
    private List<UpgradeOption> generateVehicleUpgrades() {
        List<UpgradeOption> options = new ArrayList<>();
        
        options.add(new UpgradeOption(
            UpgradeType.VEHICLE_HEALTH,
            "Blindaje +",
            "+" + (int) GameConfig.UPGRADE_HEALTH_AMOUNT + " Salud Máxima"
        ));
        
        options.add(new UpgradeOption(
            UpgradeType.VEHICLE_SPEED,
            "Motor Mejorado",
            "+" + (int) GameConfig.UPGRADE_SPEED_AMOUNT + " Velocidad"
        ));
        
        return options;
    }
    
    /**
     * Genera opciones de nuevas armas.
     */
    private List<UpgradeOption> generateNewWeaponOptions(WeaponManager weaponManager) {
        List<UpgradeOption> options = new ArrayList<>();
        List<WeaponType> available = weaponManager.getAvailableWeaponTypes();
        
        for (WeaponType type : available) {
            options.add(new UpgradeOption(
                UpgradeType.NEW_WEAPON,
                type.getDisplayName(),
                type.getDescription(),
                type
            ));
        }
        
        return options;
    }
    
    /**
     * Genera opciones de mejora para armas existentes.
     */
    private List<UpgradeOption> generateWeaponUpgrades(WeaponManager weaponManager) {
        List<UpgradeOption> options = new ArrayList<>();
        
        for (Weapon weapon : weaponManager.getWeapons()) {
            WeaponType type = weapon.getWeaponType();
            
            // Mejora de daño
            options.add(new UpgradeOption(
                UpgradeType.WEAPON_DAMAGE,
                type.getDisplayName() + ": Daño +",
                "+" + percentage(GameConfig.UPGRADE_WEAPON_DAMAGE_FACTOR) + "% Daño",
                type
            ));
            
            // Mejora de cadencia (no aplica a lanzallamas)
            if (type != WeaponType.FLAMETHROWER) {
                options.add(new UpgradeOption(
                    UpgradeType.WEAPON_FIRE_RATE,
                    type.getDisplayName() + ": Cadencia +",
                    // El factor acorta la espera entre disparos: la cadencia crece en la inversa
                    "+" + percentage(1 / GameConfig.UPGRADE_WEAPON_FIRE_RATE_FACTOR) + "% Cadencia",
                    type
                ));
            }
            
            // Mejora de área (solo para armas con área)
            if (type == WeaponType.GRENADE_LAUNCHER) {
                options.add(new UpgradeOption(
                    UpgradeType.WEAPON_IMPACT_AREA,
                    type.getDisplayName() + ": Área +",
                    "+" + percentage(GameConfig.UPGRADE_WEAPON_AREA_FACTOR) + "% Radio",
                    type
                ));
            } else if (type == WeaponType.FLAMETHROWER) {
                options.add(new UpgradeOption(
                    UpgradeType.WEAPON_IMPACT_AREA,
                    type.getDisplayName() + ": Alcance +",
                    "+" + percentage(GameConfig.UPGRADE_FLAMETHROWER_RANGE_FACTOR) + "% Alcance",
                    type
                ));
            }
            
            // Mejora de multi-target (NO para escopeta ni lanzallamas, máx 2 veces)
            if (type != WeaponType.SHOTGUN && type != WeaponType.FLAMETHROWER) {
                if (weapon.canUpgradeMultiTarget()) {
                    options.add(new UpgradeOption(
                        UpgradeType.WEAPON_MULTI_TARGET,
                        type.getDisplayName() + ": Multi-Objetivo",
                        "+" + GameConfig.UPGRADE_WEAPON_TARGET_COUNT + " Objetivo Simultáneo",
                        type
                    ));
                }
            }
            
            // Mejora de ángulo de cono (solo para lanzallamas)
            if (type == WeaponType.FLAMETHROWER) {
                Flamethrower flamethrower = (Flamethrower) weapon;
                if (flamethrower.canUpgradeConeAngle()) {
                    options.add(new UpgradeOption(
                        UpgradeType.WEAPON_CONE_ANGLE,
                        type.getDisplayName() + ": Ángulo +",
                        "+" + (int)GameConfig.UPGRADE_FLAMETHROWER_CONE_ANGLE + "° de cono",
                        type
                    ));
                }
            }
        }
        
        return options;
    }
    
    private static int percentage(float factor) {
        return Math.round((factor - 1) * 100);
    }
    
    /**
     * Aplica una mejora al jugador.
     * @param option Opción de mejora seleccionada
     * @param player Jugador
     * @param weaponManager Gestor de armas
     * @return true si se aplicó exitosamente
     */
    public boolean applyUpgrade(UpgradeOption option, Player player, WeaponManager weaponManager) {
        switch (option.getType()) {
            case VEHICLE_HEALTH:
                player.upgradeMaxHealth(GameConfig.UPGRADE_HEALTH_AMOUNT);
                return true;
                
            case VEHICLE_SPEED:
                player.upgradeSpeed(GameConfig.UPGRADE_SPEED_AMOUNT);
                return true;
                
            case NEW_WEAPON:
                return weaponManager.addWeapon(option.getWeaponType());
                
            default:
                return upgradeWeapon(option, weaponManager);
        }
    }
    
    /**
     * Aplica una mejora al arma de la opción y, si prospera, le sube el nivel.
     */
    private boolean upgradeWeapon(UpgradeOption option, WeaponManager weaponManager) {
        Weapon weapon = weaponManager.getWeapon(option.getWeaponType());
        if (weapon == null) {
            return false;
        }
        
        boolean applied = switch (option.getType()) {
            case WEAPON_DAMAGE -> {
                weapon.upgradeDamage(GameConfig.UPGRADE_WEAPON_DAMAGE_FACTOR);
                yield true;
            }
            case WEAPON_FIRE_RATE -> {
                weapon.upgradeFireRate(GameConfig.UPGRADE_WEAPON_FIRE_RATE_FACTOR);
                yield true;
            }
            case WEAPON_IMPACT_AREA -> {
                weapon.upgradeImpactArea(option.getWeaponType() == WeaponType.FLAMETHROWER
                        ? GameConfig.UPGRADE_FLAMETHROWER_RANGE_FACTOR
                        : GameConfig.UPGRADE_WEAPON_AREA_FACTOR);
                yield true;
            }
            case WEAPON_MULTI_TARGET -> weapon.upgradeTargetCount(GameConfig.UPGRADE_WEAPON_TARGET_COUNT);
            case WEAPON_CONE_ANGLE -> weapon.upgradeConeAngle(GameConfig.UPGRADE_FLAMETHROWER_CONE_ANGLE);
            default -> false;
        };
        
        if (applied) {
            weapon.upgradeLevel();
        }
        return applied;
    }
}
