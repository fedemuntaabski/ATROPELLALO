package com.atropellalo.game.config;

/**
 * Configuración centralizada del juego.
 * Modifica estos valores para ajustar el balance del juego.
 * 
 * Esta clase utiliza constantes estáticas para facilitar el acceso
 * y la modificación de parámetros del juego.
 */
public final class GameConfig {
    
    private GameConfig() {
        // Clase de configuración, no instanciable
    }
    
    // ==================== JUGADOR ====================
    
    /** Salud máxima del jugador */
    public static final float PLAYER_MAX_HEALTH = 100.0f;
    
    /** Salud inicial del jugador */
    public static final float PLAYER_INITIAL_HEALTH = 100.0f;
    
    /** Combustible máximo del jugador */
    public static final float PLAYER_MAX_FUEL = 100.0f;
    
    /** Combustible inicial del jugador */
    public static final float PLAYER_INITIAL_FUEL = 100.0f;
    
    /** Consumo de combustible por segundo mientras se mueve */
    public static final float FUEL_CONSUMPTION_RATE = 2.0f;
    
    /** Velocidad que se pierde sin combustible (0.7 = queda el 30%) */
    public static final float NO_FUEL_SPEED_PENALTY = 0.7f;
    
    /** Velocidad del jugador en píxeles por segundo */
    public static final float PLAYER_SPEED = 200.0f;
    
    /** Tamaño del jugador en píxeles (para compatibilidad - deprecado) */
    public static final int PLAYER_SIZE = 32;
    
    /** Ancho del jugador en píxeles (camioneta) */
    public static final int PLAYER_WIDTH = 70;
    
    /** Alto del jugador en píxeles (camioneta) */
    public static final int PLAYER_HEIGHT = 145;
    
    // ==================== LOOT - COMBUSTIBLE ====================
    
    /** Cantidad de combustible que restaura cada item de fuel */
    public static final float FUEL_RESTORE_AMOUNT = 25.0f;
    
    /** Tamaño del item de combustible en píxeles */
    public static final int FUEL_SIZE = 24;
    
    /** Intervalo mínimo de spawn de combustible (segundos) */
    public static final float FUEL_SPAWN_INTERVAL_MIN = 3.0f;
    
    /** Intervalo máximo de spawn de combustible (segundos) */
    public static final float FUEL_SPAWN_INTERVAL_MAX = 6.0f;
    
    /** Cantidad máxima de items de combustible en el mapa */
    public static final int FUEL_MAX_ON_MAP = 8;
    
    /** Cantidad inicial de combustible en el mapa */
    public static final int FUEL_INITIAL_SPAWN = 3;
    
    // ==================== LOOT - CHATARRA ====================
    
    /** Cantidad de salud que restaura cada item de chatarra */
    public static final float SCRAP_HEAL_AMOUNT = 20.0f;
    
    /** Tamaño del item de chatarra en píxeles */
    public static final int SCRAP_SIZE = 22;
    
    /** Intervalo mínimo de spawn de chatarra (segundos) */
    public static final float SCRAP_SPAWN_INTERVAL_MIN = 4.0f;
    
    /** Intervalo máximo de spawn de chatarra (segundos) */
    public static final float SCRAP_SPAWN_INTERVAL_MAX = 9.0f;
    
    /** Cantidad máxima de items de chatarra en el mapa */
    public static final int SCRAP_MAX_ON_MAP = 5;
    
    /** Cantidad inicial de chatarra en el mapa */
    public static final int SCRAP_INITIAL_SPAWN = 2;
    
    // ==================== COLISIONES ====================
    
    /** Distancia para recoger loot (en píxeles desde el centro) */
    public static final float LOOT_PICKUP_DISTANCE = 30.0f;
    
    // ==================== HUD ====================
    
    /** Ancho de las barras del HUD */
    public static final int HUD_BAR_WIDTH = 200;
    
    /** Alto de las barras del HUD */
    public static final int HUD_BAR_HEIGHT = 20;
    
    /** Margen del HUD desde los bordes de la pantalla */
    public static final int HUD_MARGIN = 20;
    
    /** Espaciado entre elementos del HUD */
    public static final int HUD_SPACING = 10;
    
    // ==================== MUNDO ====================
    
    /** Ancho del mundo en píxeles */
    public static final int WORLD_WIDTH = 2560;
    
    /** Alto del mundo en píxeles */
    public static final int WORLD_HEIGHT = 1440;
    
    /** Margen de spawn de loot desde los bordes del mundo */
    public static final int LOOT_SPAWN_MARGIN = 75;
    
    // ==================== ENEMIGOS - GENERAL ====================
    
    /** Cooldown de daño al jugador por contacto (segundos) */
    public static final float ENEMY_DAMAGE_COOLDOWN = 0.35f;
    
    /** Tiempo entre dos golpes de contacto de un jefe (segundos) */
    public static final float BOSS_DAMAGE_COOLDOWN = 1.0f;
    
    /** Distancia de colisión entre jugador y enemigo */
    public static final float ENEMY_COLLISION_DISTANCE = 25.0f;
    
    /** Margen de spawn de enemigos desde los bordes */
    public static final int ENEMY_SPAWN_MARGIN = 150;
    
    /** Distancia mínima de spawn desde el jugador */
    public static final float ENEMY_MIN_SPAWN_DISTANCE = 150.0f;
    
    // ==================== ENEMIGOS - ZOMBIE RÁPIDO ====================
    
    /** Velocidad del zombie rápido (píxeles/segundo) */
    public static final float FAST_ZOMBIE_SPEED = 150.0f;
    
    /** Salud del zombie rápido */
    public static final float FAST_ZOMBIE_HEALTH = 30.0f;
    
    /** Tamaño del zombie rápido */
    public static final int FAST_ZOMBIE_SIZE = 24;
    
    /** Daño del zombie rápido al jugador */
    public static final float FAST_ZOMBIE_DAMAGE = 6.0f;
    
    // ==================== ENEMIGOS - ZOMBIE LENTO ====================
    
    /** Velocidad del zombie lento (píxeles/segundo) */
    public static final float SLOW_ZOMBIE_SPEED = 50.0f;
    
    /** Salud del zombie lento */
    public static final float SLOW_ZOMBIE_HEALTH = 100.0f;
    
    /** Tamaño del zombie lento */
    public static final int SLOW_ZOMBIE_SIZE = 36;
    
    /** Daño del zombie lento al jugador */
    public static final float SLOW_ZOMBIE_DAMAGE = 12.0f;
    
    // ==================== ENEMIGOS - ZOMBIE EXPLOSIVO ====================
    
    /** Velocidad del zombie explosivo (píxeles/segundo) */
    public static final float EXPLOSIVE_ZOMBIE_SPEED = 80.0f;
    
    /** Salud del zombie explosivo */
    public static final float EXPLOSIVE_ZOMBIE_HEALTH = 40.0f;
    
    /** Tamaño del zombie explosivo */
    public static final int EXPLOSIVE_ZOMBIE_SIZE = 28;
    
    /** Daño del zombie explosivo al jugador (contacto) */
    public static final float EXPLOSIVE_ZOMBIE_DAMAGE = 10.0f;
    
    /** Radio de explosión al morir */
    public static final float EXPLOSIVE_ZOMBIE_RADIUS = 80.0f;
    
    /** Daño de la explosión */
    public static final float EXPLOSIVE_ZOMBIE_EXPLOSION_DAMAGE = 25.0f;
    
    // ==================== ENEMIGOS - ZOMBIE ESCUPIDOR (SPITTER) ====================
    
    /** Velocidad del zombie escupidor (píxeles/segundo) */
    public static final float SPITTER_ZOMBIE_SPEED = 60.0f;
    
    /** Salud del zombie escupidor */
    public static final float SPITTER_ZOMBIE_HEALTH = 50.0f;
    
    /** Tamaño del zombie escupidor */
    public static final int SPITTER_ZOMBIE_SIZE = 28;
    
    /** Daño del zombie escupidor por contacto */
    public static final float SPITTER_ZOMBIE_DAMAGE = 6.0f;
    
    /** Daño del proyectil de ácido */
    public static final float SPITTER_PROJECTILE_DAMAGE = 12.0f;
    
    /** Velocidad del proyectil de ácido */
    public static final float SPITTER_PROJECTILE_SPEED = 180.0f;
    
    /** Rango de disparo del escupidor */
    public static final float SPITTER_ATTACK_RANGE = 280.0f;
    
    /** Intervalo entre disparos (segundos) */
    public static final float SPITTER_FIRE_RATE = 2.5f;
    
    /** Radio del charco corrosivo */
    public static final float SPITTER_PUDDLE_RADIUS = 35.0f;
    
    /** Duración del charco corrosivo (segundos) */
    public static final float SPITTER_PUDDLE_DURATION = 4.0f;
    
    /** Daño por segundo del charco corrosivo */
    public static final float SPITTER_PUDDLE_DAMAGE = 8.0f;
    
    // ==================== ENEMIGOS - ZOMBIE BUFFER (WAR CRIER) ====================
    
    /** Velocidad del zombie buffer (píxeles/segundo) */
    public static final float BUFFER_ZOMBIE_SPEED = 45.0f;
    
    /** Salud del zombie buffer */
    public static final float BUFFER_ZOMBIE_HEALTH = 70.0f;
    
    /** Tamaño del zombie buffer */
    public static final int BUFFER_ZOMBIE_SIZE = 32;
    
    /** Daño del zombie buffer por contacto (muy bajo) */
    public static final float BUFFER_ZOMBIE_DAMAGE = 4.0f;
    
    /** Radio del aura de buff */
    public static final float BUFFER_AURA_RADIUS = 150.0f;
    
    /** Bonus de velocidad para aliados (porcentaje) */
    public static final float BUFFER_SPEED_BONUS = 0.20f;
    
    /** Bonus de daño para aliados (porcentaje) */
    public static final float BUFFER_DAMAGE_BONUS = 0.15f;
    
    /** Duración del buff después de salir del aura (segundos) */
    public static final float BUFFER_BUFF_DURATION = 3.0f;
    
    /** Intervalo de pulso del aura (segundos) */
    public static final float BUFFER_AURA_PULSE_RATE = 0.5f;
    
    // ==================== ENEMIGOS - ZOMBIE PORTADOR (BROOD CARRIER) ====================
    
    /** Velocidad del zombie portador (píxeles/segundo) */
    public static final float BROOD_CARRIER_SPEED = 35.0f;
    
    /** Salud del zombie portador (alta) */
    public static final float BROOD_CARRIER_HEALTH = 120.0f;
    
    /** Tamaño del zombie portador */
    public static final int BROOD_CARRIER_SIZE = 40;
    
    /** Daño del zombie portador por contacto (bajo) */
    public static final float BROOD_CARRIER_DAMAGE = 8.0f;
    
    /** Cantidad de zombies rápidos generados al morir */
    public static final int BROOD_CARRIER_SPAWN_COUNT = 6;
    
    /** Radio de spawn de los zombies pequeños */
    public static final float BROOD_CARRIER_SPAWN_RADIUS = 50.0f;
    
    /** Factor de salud de los zombies generados (respecto al zombie rápido base) */
    public static final float BROOD_CARRIER_SPAWN_HEALTH_SCALE = 0.5f;
    
    /** Factor de daño de los zombies generados */
    public static final float BROOD_CARRIER_SPAWN_DAMAGE_SCALE = 0.6f;
    
    // ==================== SISTEMA DE OLEADAS ====================
    
    /** Número base de enemigos por oleada */
    public static final int WAVE_BASE_ENEMIES = 8;
    
    /** Incremento de enemigos por oleada */
    public static final int WAVE_ENEMY_INCREMENT = 4;
    
    /** Máximo de enemigos simultáneos en el mapa */
    public static final int MAX_ENEMIES_ON_MAP = 100;
    
    /** Intervalo de spawn entre enemigos de una oleada (segundos) */
    public static final float ENEMY_SPAWN_INTERVAL = 0.4f;
    
    /** Peso del zombie rápido en el sorteo de aparición */
    public static final int FAST_ZOMBIE_SPAWN_CHANCE = 50;
    
    /** Peso del zombie lento en el sorteo de aparición */
    public static final int SLOW_ZOMBIE_SPAWN_CHANCE = 30;
    
    /** Peso del zombie explosivo en el sorteo de aparición */
    public static final int EXPLOSIVE_ZOMBIE_SPAWN_CHANCE = 15;
    
    /** Peso del zombie escupidor en el sorteo de aparición */
    public static final int SPITTER_ZOMBIE_SPAWN_CHANCE = 12;
    
    /** Peso del zombie buffer en el sorteo de aparición */
    public static final int BUFFER_ZOMBIE_SPAWN_CHANCE = 8;
    
    /** Peso del zombie portador en el sorteo de aparición */
    public static final int BROOD_CARRIER_SPAWN_CHANCE = 5;
    
    /** Oleada mínima para spawn de escupidores */
    public static final int SPITTER_MIN_WAVE = 3;
    
    /** Oleada mínima para spawn de buffers */
    public static final int BUFFER_MIN_WAVE = 4;
    
    /** Oleada mínima para spawn de portadores */
    public static final int BROOD_CARRIER_MIN_WAVE = 6;
    
    // ==================== ARMAS - PISTOLA ====================
    
    /** Daño de la pistola por disparo */
    public static final float PISTOL_DAMAGE = 18.0f;
    
    /** Rango de la pistola (píxeles) */
    public static final float PISTOL_RANGE = 280.0f;
    
    /** Delay entre disparos (segundos) */
    public static final float PISTOL_FIRE_DELAY = 0.65f;
    
    /** Disparos simultáneos de la pistola */
    public static final int PISTOL_PROJECTILE_COUNT = 1;
    
    /** Área de impacto de la pistola */
    public static final float PISTOL_IMPACT_AREA = 0.0f;
    
    /** Velocidad del proyectil (píxeles/segundo) */
    public static final float PROJECTILE_SPEED = 400.0f;
    
    /** Tamaño del proyectil (píxeles) */
    public static final int PROJECTILE_SIZE = 8;
    
    // ==================== ARMAS - AMETRALLADORA LIGERA ====================
    
    /** Daño de la ametralladora por disparo (bajo) */
    public static final float LMG_DAMAGE = 3.5f;
    
    /** Rango de la ametralladora (medio) */
    public static final float LMG_RANGE = 220.0f;
    
    /** Delay entre disparos (muy bajo - alta cadencia) */
    public static final float LMG_FIRE_DELAY = 0.18f;
    
    /** Disparos simultáneos de la ametralladora */
    public static final int LMG_PROJECTILE_COUNT = 1;
    
    /** Área de impacto de la ametralladora */
    public static final float LMG_IMPACT_AREA = 0.0f;
    
    // ==================== ARMAS - LANZAGRANADAS ====================
    
    /** Daño del lanzagranadas (muy alto) */
    public static final float GRENADE_DAMAGE = 50.0f;
    
    /** Rango del lanzagranadas (medio) */
    public static final float GRENADE_RANGE = 200.0f;
    
    /** Delay entre disparos (alto - baja cadencia) */
    public static final float GRENADE_FIRE_DELAY = 2.0f;
    
    /** Disparos simultáneos del lanzagranadas */
    public static final int GRENADE_PROJECTILE_COUNT = 1;
    
    /** Radio de explosión de la granada */
    public static final float GRENADE_EXPLOSION_RADIUS = 60.0f;
    
    /** Velocidad del proyectil de granada */
    public static final float GRENADE_PROJECTILE_SPEED = 250.0f;
    
    // ==================== ARMAS - ESCOPETA ====================
    
    /** Daño de la escopeta por proyectil (alto) */
    public static final float SHOTGUN_DAMAGE = 20.0f;
    
    /** Rango de la escopeta (corto) */
    public static final float SHOTGUN_RANGE = 160.0f;
    
    /** Delay entre disparos (medio) */
    public static final float SHOTGUN_FIRE_DELAY = 0.9f;
    
    /** Proyectiles por disparo */
    public static final int SHOTGUN_PROJECTILE_COUNT = 6;
    
    /** Ángulo de dispersión total (grados) */
    public static final float SHOTGUN_SPREAD_ANGLE = 48.0f;
    
    /** Velocidad de los proyectiles */
    public static final float SHOTGUN_PROJECTILE_SPEED = 350.0f;
    
    // ==================== ARMAS - LANZALLAMAS ====================
    
    /** Daño del lanzallamas por tick */
    public static final float FLAMETHROWER_DAMAGE = 12.0f;
    
    /** Rango del lanzallamas (corto-medio) */
    public static final float FLAMETHROWER_RANGE = 130.0f;
    
    /** Ángulo del cono del lanzallamas (grados) */
    public static final float FLAMETHROWER_CONE_ANGLE = 65.0f;
    
    /** Tick rate del daño del lanzallamas (segundos) - cada cuanto aplica daño */
    public static final float FLAMETHROWER_TICK_RATE = 0.12f;
    
    // ==================== ARMAS - RIFLE DE FRANCOTIRADOR (SNIPER RAILGUN) ====================
    
    /** Daño del rifle de francotirador (muy alto - one-shot mayoría de enemigos) */
    public static final float SNIPER_DAMAGE = 100.0f;
    
    /** Rango del rifle de francotirador (muy largo) */
    public static final float SNIPER_RANGE = 500.0f;
    
    /** Delay entre disparos (muy alto - cadencia baja) */
    public static final float SNIPER_FIRE_DELAY = 3.5f;
    
    /** Cantidad de enemigos que atraviesa el proyectil */
    public static final int SNIPER_PENETRATION = 4;
    
    /** Velocidad del proyectil del francotirador */
    public static final float SNIPER_PROJECTILE_SPEED = 800.0f;
    
    /** Tamaño del proyectil del francotirador */
    public static final int SNIPER_PROJECTILE_SIZE = 12;
    
    /** Ancho del rayo del francotirador para colisiones */
    public static final float SNIPER_RAY_WIDTH = 3.0f;
    
    /** Duración visual del rastro del francotirador (segundos) */
    public static final float SNIPER_TRAIL_DURATION = 0.08f;
    
    // ==================== SISTEMA DE XP Y NIVELES ====================
    
    /** Tamaño del orbe de XP */
    public static final int XP_ORB_SIZE = 12;
    
    /** Distancia de atracción magnética del orbe */
    public static final float XP_ORB_MAGNET_DISTANCE = 120.0f;
    
    /** Velocidad de atracción del orbe */
    public static final float XP_ORB_MAGNET_SPEED = 250.0f;
    
    /** Distancia de recolección del orbe */
    public static final float XP_ORB_PICKUP_DISTANCE = 25.0f;
    
    /** XP base otorgado por zombie rápido */
    public static final int XP_FAST_ZOMBIE = 12;
    
    /** XP base otorgado por zombie lento */
    public static final int XP_SLOW_ZOMBIE = 30;
    
    /** XP base otorgado por zombie explosivo */
    public static final int XP_EXPLOSIVE_ZOMBIE = 22;
    
    /** XP base otorgado por zombie escupidor */
    public static final int XP_SPITTER_ZOMBIE = 28;
    
    /** XP base otorgado por zombie buffer */
    public static final int XP_BUFFER_ZOMBIE = 35;
    
    /** XP base otorgado por zombie portador */
    public static final int XP_BROOD_CARRIER = 40;
    
    /** XP requerido para nivel 1 -> 2 */
    public static final int XP_BASE_TO_LEVEL_UP = 80;
    
    /** Factor de incremento de XP por nivel */
    public static final float XP_LEVEL_SCALING = 1.25f;
    
    // ==================== MEJORAS/UPGRADES ====================
    
    /** Cantidad de mejora de salud máxima */
    public static final float UPGRADE_HEALTH_AMOUNT = 25.0f;
    
    /** Cantidad de mejora de velocidad */
    public static final float UPGRADE_SPEED_AMOUNT = 25.0f;
    
    /** Factor de mejora de daño de arma */
    public static final float UPGRADE_WEAPON_DAMAGE_FACTOR = 1.25f;
    
    /** Factor de mejora de cadencia de arma */
    public static final float UPGRADE_WEAPON_FIRE_RATE_FACTOR = 0.83f;
    
    /** Factor de mejora del radio de explosión del lanzagranadas */
    public static final float UPGRADE_WEAPON_AREA_FACTOR = 1.3f;
    
    /** Factor de mejora del alcance del lanzallamas */
    public static final float UPGRADE_FLAMETHROWER_RANGE_FACTOR = 1.3f;
    
    /** Incremento de objetivos simultáneos (multi-target) */
    public static final int UPGRADE_WEAPON_TARGET_COUNT = 1;
    
    /** Máximo de mejoras de multi-target por arma */
    public static final int MAX_MULTI_TARGET_UPGRADES = 2;
    
    /** Incremento de ángulo del lanzallamas por mejora (grados) */
    public static final float UPGRADE_FLAMETHROWER_CONE_ANGLE = 15.0f;
    
    /** Ángulo máximo del cono del lanzallamas (grados) */
    public static final float FLAMETHROWER_MAX_CONE_ANGLE = 180.0f;
    
    /** Máximo de armas que puede tener el jugador */
    public static final int MAX_WEAPONS = 4;
    
    // ==================== ESCALADO DE OLEADAS ====================
    
    /** Factor de escalado de vida de enemigos por oleada */
    public static final float WAVE_HEALTH_SCALING = 1.04f;
    
    /** Factor de escalado de velocidad de enemigos por oleada */
    public static final float WAVE_SPEED_SCALING = 1.015f;
    
    /** Factor de escalado de daño de enemigos por oleada */
    public static final float WAVE_DAMAGE_SCALING = 1.025f;
    
    /** Factor de escalado de XP de enemigos por oleada */
    public static final float WAVE_XP_SCALING = 1.06f;
    
    // ==================== BONIFICACIONES DE NIVEL ====================
    
    /** Combustible otorgado al subir de nivel */
    public static final float LEVEL_UP_FUEL_BONUS = 15.0f;
    
    // ==================== JEFE - EL APLASTADOR (BRUISER) - OLEADA 5 ====================
    
    /** Salud del Aplastador (muy alta) */
    public static final float BRUISER_BOSS_HEALTH = 700.0f;
    
    /** Velocidad del Aplastador (baja-media) */
    public static final float BRUISER_BOSS_SPEED = 65.0f;
    
    /** Tamaño del Aplastador */
    public static final int BRUISER_BOSS_SIZE = 74;
    
    /** Daño por contacto del Aplastador (alto) */
    public static final float BRUISER_BOSS_CONTACT_DAMAGE = 15.0f;
    
    /** Radio del golpe de terremoto */
    public static final float BRUISER_EARTHQUAKE_RADIUS = 150.0f;
    
    /** Daño del golpe de terremoto */
    public static final float BRUISER_EARTHQUAKE_DAMAGE = 20.0f;
    
    /** Cooldown del golpe de terremoto (segundos) */
    public static final float BRUISER_EARTHQUAKE_COOLDOWN = 3.0f;
    
    /** Velocidad de la carga frontal */
    public static final float BRUISER_CHARGE_SPEED = 500.0f;
    
    /** Daño de la carga frontal */
    public static final float BRUISER_CHARGE_DAMAGE = 30.0f;
    
    /** Duración de la carga (segundos) */
    public static final float BRUISER_CHARGE_DURATION = 2.0f;
    
    /** Cooldown de la carga (segundos) */
    public static final float BRUISER_CHARGE_COOLDOWN = 5.0f;
    
    /** Distancia mínima para activar carga */
    public static final float BRUISER_CHARGE_MIN_DISTANCE = 150.0f;
    
    /** XP otorgado por el Aplastador */
    public static final int XP_BRUISER_BOSS = 650;
    
    /** Oleada en la que aparece el Aplastador */
    public static final int BRUISER_BOSS_WAVE = 5;
    
    // ==================== JEFE - EL INFECTADOR (INFECTOR) - OLEADA 10 ====================
    
    /** Salud del Infectador (media-alta) */
    public static final float INFECTOR_BOSS_HEALTH = 650.0f;
    
    /** Velocidad del Infectador (media) */
    public static final float INFECTOR_BOSS_SPEED = 60.0f;
    
    /** Tamaño del Infectador */
    public static final int INFECTOR_BOSS_SIZE = 66;
    
    /** Daño por contacto del Infectador (medio) */
    public static final float INFECTOR_BOSS_CONTACT_DAMAGE = 10.0f;
    
    /** Radio de la nube tóxica periódica */
    public static final float INFECTOR_TOXIC_CLOUD_RADIUS = 100.0f;
    
    /** Daño de la nube tóxica en cada tick */
    public static final float INFECTOR_TOXIC_CLOUD_DAMAGE = 4.0f;
    
    /** Intervalo de tick de la nube tóxica (segundos) */
    public static final float INFECTOR_TOXIC_TICK_RATE = 0.5f;
    
    /** Radio de la bomba química */
    public static final float INFECTOR_CHEMICAL_BOMB_RADIUS = 70.0f;
    
    /** Duración de la poza tóxica (segundos) */
    public static final float INFECTOR_TOXIC_POOL_DURATION = 6.0f;
    
    /** Daño de la poza tóxica en cada tick */
    public static final float INFECTOR_TOXIC_POOL_DAMAGE = 4.0f;
    
    /** Cooldown de la bomba química (segundos) */
    public static final float INFECTOR_BOMB_COOLDOWN = 3.0f;
    
    /** Radio de la explosión final al morir */
    public static final float INFECTOR_DEATH_EXPLOSION_RADIUS = 100.0f;
    
    /** Daño de la explosión final */
    public static final float INFECTOR_DEATH_EXPLOSION_DAMAGE = 35.0f;
    
    /** XP otorgado por el Infectador */
    public static final int XP_INFECTOR_BOSS = 750;
    
    /** Oleada en la que aparece el Infectador */
    public static final int INFECTOR_BOSS_WAVE = 10;
    
    // ==================== SONIDO ====================
    
    /** Habilitar/deshabilitar sonido global */
    public static final boolean SOUND_ENABLED = true;
    
    /** Volumen maestro (0.0 - 1.0) */
    public static final float SOUND_MASTER_VOLUME = 0.8f;
    
    /** Volumen de efectos de armas (0.0 - 1.0) */
    public static final float SOUND_WEAPON_VOLUME = 0.55f;
    
    /** Usar loop para armas continuas (lanzallamas) */
    public static final boolean SOUND_WEAPON_LOOP_ENABLED = true;
    
    // ==================== EFECTOS VISUALES (VFX) ====================
    
    /** Duración del efecto de explosión (segundos) */
    public static final float VFX_EXPLOSION_DURATION = 0.5f;
    
    /** Cantidad de partículas en explosión */
    public static final int VFX_EXPLOSION_PARTICLE_COUNT = 20;
    
    /** Cantidad de chispas en explosión */
    public static final int VFX_EXPLOSION_SPARK_COUNT = 15;
    
    /** Partículas por segundo del lanzallamas */
    public static final float VFX_FLAME_PARTICLES_PER_SECOND = 120f;
    
    /** Probabilidad de generar brasas (por frame a 60fps) */
    public static final float VFX_FLAME_EMBER_CHANCE = 0.5f;
}
