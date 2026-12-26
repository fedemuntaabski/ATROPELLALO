package com.atropellalo.game.weapon;

import com.atropellalo.game.config.GameConfig;

/**
 * Tipos de armas disponibles en el juego.
 */
public enum WeaponType {
    
    /** Pistola - arma inicial del jugador */
    PISTOL("Pistola", "Arma básica con disparo preciso"),
    
    /** Ametralladora ligera - alta cadencia, bajo daño */
    LIGHT_MACHINE_GUN("Ametralladora Ligera", "Alta cadencia de fuego, daño bajo"),
    
    /** Lanzagranadas - alto daño en área, baja cadencia */
    GRENADE_LAUNCHER("Lanzagranadas", "Explosión sobre el enemigo más cercano"),
    
    /** Lanzallamas - daño continuo en cono */
    FLAMETHROWER("Lanzallamas", "Daño continuo en área cercana"),
    
    /** Escopeta - alto daño, rango corto, múltiples proyectiles */
    SHOTGUN("Escopeta", "Alto daño, rango corto, " + GameConfig.SHOTGUN_PROJECTILE_COUNT + " proyectiles"),
    
    /** Rifle de francotirador - daño puntual altísimo, penetración */
    SNIPER_RAILGUN("Rifle de Francotirador", "Daño extremo, atraviesa hasta " + GameConfig.SNIPER_PENETRATION + " enemigos");
    
    private final String displayName;
    private final String description;
    
    WeaponType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }
    
    /**
     * Obtiene el nombre para mostrar del arma.
     * @return Nombre del arma
     */
    public String getDisplayName() {
        return displayName;
    }
    
    /**
     * Obtiene la descripción del arma.
     * @return Descripción del arma
     */
    public String getDescription() {
        return description;
    }
}
