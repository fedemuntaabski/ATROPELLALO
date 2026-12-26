package com.atropellalo.game.enemy;

/**
 * Enemigo que puede recibir el aumento temporal del aura de un potenciador.
 */
public interface BuffableEnemy {
    void applyBuff(float speedBonus, float damageBonus, float duration);
}
