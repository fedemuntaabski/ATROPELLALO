package com.atropellalo.game.sound;

import com.atropellalo.game.weapon.WeaponType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class SoundManagerTest {

    @Test
    void sinSalidaDeAudioElJuegoSigueEnSilencio() {
        // Es lo que lanza AudioSystem.getClip() en un equipo sin placa de sonido
        SoundManager.ClipFactory noDevice = () -> {
            throw new IllegalArgumentException("No line matching Clip is supported");
        };

        assertDoesNotThrow(() -> {
            SoundManager sound = new SoundManager(noDevice);
            sound.setSoundEnabled(true);
            sound.playMenuMusic();
            sound.playGameplayMusic();
            sound.playWeaponSound(WeaponType.PISTOL);
            sound.startWeaponLoop(WeaponType.FLAMETHROWER);
            sound.playExplosionSound();
            sound.stopAllSounds();
            sound.stopMusic();
        });
    }
}
