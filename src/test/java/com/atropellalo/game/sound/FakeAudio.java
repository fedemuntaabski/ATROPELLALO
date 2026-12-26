package com.atropellalo.game.sound;

import javax.sound.sampled.Clip;
import java.lang.reflect.Proxy;

/**
 * Sustituye la placa de sonido por clips falsos que solo recuerdan si están sonando,
 * para probar los sonidos en un equipo sin audio.
 */
public final class FakeAudio implements AutoCloseable {

    private final SoundManager sound = new SoundManager(FakeAudio::fakeClip);
    private final SoundManager previous = SoundManager.replaceInstance(sound);

    public SoundManager sound() {
        sound.setSoundEnabled(true);
        return sound;
    }

    @Override
    public void close() {
        sound.setSoundEnabled(false);
        SoundManager.replaceInstance(previous);
    }

    private static Clip fakeClip() {
        boolean[] running = new boolean[1];
        return (Clip) Proxy.newProxyInstance(Clip.class.getClassLoader(), new Class<?>[] {Clip.class},
                (proxy, method, args) -> switch (method.getName()) {
                    case "start" -> {
                        running[0] = true;
                        yield null;
                    }
                    case "loop" -> {
                        running[0] = (int) args[0] != 0;
                        yield null;
                    }
                    case "stop", "close" -> {
                        running[0] = false;
                        yield null;
                    }
                    case "isRunning", "isActive" -> running[0];
                    case "getFramePosition" -> 0;
                    // Sin control de volumen, como algunas placas reales
                    case "getControl" -> throw new IllegalArgumentException("sin control de volumen");
                    default -> null;
                });
    }
}
