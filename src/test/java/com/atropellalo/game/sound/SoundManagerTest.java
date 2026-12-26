package com.atropellalo.game.sound;

import com.atropellalo.game.weapon.WeaponType;
import org.junit.jupiter.api.Test;

import javax.sound.sampled.Clip;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SoundManagerTest {

    @Test
    void detenerTodoTambienDetieneLasExplosiones() {
        List<Clip> clips = new ArrayList<>();
        SoundManager sound = new SoundManager(() -> {
            Clip clip = FakeAudio.fakeClip(new ArrayList<>());
            clips.add(clip);
            return clip;
        });
        sound.setSoundEnabled(true);
        sound.playExplosionSound();
        assertTrue(clips.stream().anyMatch(Clip::isRunning));

        sound.stopAllSounds();

        assertFalse(clips.stream().anyMatch(Clip::isRunning));
        sound.setSoundEnabled(false);
    }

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
