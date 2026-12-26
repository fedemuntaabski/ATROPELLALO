package com.atropellalo.game.sound;

import org.junit.jupiter.api.Test;

import javax.sound.sampled.Clip;
import javax.swing.SwingUtilities;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MusicLoadingTest {

    private final List<String> musicCalls = new CopyOnWriteArrayList<>();
    private final CompletableFuture<Thread> loadingThread = new CompletableFuture<>();
    private final CountDownLatch finishLoading = new CountDownLatch(1);
    private volatile boolean loadingMusic;

    @Test
    void laMusicaSeDecodificaFueraDelHiloQueLaPide() throws Exception {
        SoundManager sound = soundWithSlowMusic();
        finishLoading.countDown();

        SwingUtilities.invokeAndWait(sound::playMenuMusic);

        Thread loader = loadingThread.get(5, TimeUnit.SECONDS);
        CompletableFuture<Thread> eventThread = new CompletableFuture<>();
        SwingUtilities.invokeAndWait(() -> eventThread.complete(Thread.currentThread()));
        assertNotEquals(eventThread.get(), loader);
        waitFor("loop");
        sound.setSoundEnabled(false);
    }

    @Test
    void siSeDetieneMientrasCargaNoArrancaDespues() throws Exception {
        SoundManager sound = soundWithSlowMusic();

        SwingUtilities.invokeAndWait(sound::playMenuMusic);
        loadingThread.get(5, TimeUnit.SECONDS);
        SwingUtilities.invokeAndWait(sound::stopMusic);
        finishLoading.countDown();

        waitFor("close");
        assertFalse(musicCalls.contains("loop"));
        sound.setSoundEnabled(false);
    }

    // Los efectos se cargan al instante; la música espera a finishLoading
    private SoundManager soundWithSlowMusic() {
        SoundManager sound = new SoundManager(() -> {
            if (!loadingMusic) {
                return FakeAudio.fakeClip(new CopyOnWriteArrayList<>());
            }
            loadingThread.complete(Thread.currentThread());
            if (!SwingUtilities.isEventDispatchThread()) {
                awaitFinishLoading();
            }
            Clip clip = FakeAudio.fakeClip(musicCalls);
            return clip;
        });
        loadingMusic = true;
        sound.setSoundEnabled(true);
        return sound;
    }

    private void awaitFinishLoading() {
        try {
            assertTrue(finishLoading.await(5, TimeUnit.SECONDS));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void waitFor(String call) throws InterruptedException {
        for (int i = 0; i < 500 && !musicCalls.contains(call); i++) {
            Thread.sleep(10);
        }
        assertTrue(musicCalls.contains(call), "nunca se llamó a " + call + ": " + musicCalls);
    }
}
