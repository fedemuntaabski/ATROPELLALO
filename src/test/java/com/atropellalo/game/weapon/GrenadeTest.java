package com.atropellalo.game.weapon;

import com.atropellalo.game.enemy.Enemy;
import com.atropellalo.game.enemy.SlowZombie;
import com.atropellalo.game.sound.FakeAudio;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class GrenadeTest {

    @Test
    void laGranadaQueNoImpactaExplotaAlLlegarADestino() {
        try (FakeAudio audio = new FakeAudio()) {
            WeaponManager weapons = new WeaponManager();
            weapons.addWeapon(WeaponType.GRENADE_LAUNCHER);
            Enemy target = centeredAt(625, 500);
            List<Enemy> enemies = new ArrayList<>(List.of(target));
            weapons.update(0.02f, 500, 500, enemies, false);

            // El objetivo se va; otro queda cerca del destino pero fuera de la trayectoria
            target.setPosition(2000, 1500);
            Enemy bystander = centeredAt(625, 540);
            enemies.add(bystander);
            for (int frame = 1; frame < 28; frame++) {
                weapons.update(0.02f, 500, 500, enemies, false);
            }

            assertTrue(bystander.getHealth() < bystander.getMaxHealth());
        }
    }

    private static Enemy centeredAt(float x, float y) {
        SlowZombie zombie = new SlowZombie(0, 0);
        zombie.setPosition(x - zombie.getSize() / 2f, y - zombie.getSize() / 2f);
        return zombie;
    }
}
