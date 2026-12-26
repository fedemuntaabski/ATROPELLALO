package com.atropellalo.game.sprite;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpriteLoaderTest {

    private final Logger logger = Logger.getLogger(SpriteLoader.class.getName());
    private final List<LogRecord> records = new ArrayList<>();
    private final Handler recorder = new Handler() {
        @Override
        public void publish(LogRecord record) {
            records.add(record);
        }

        @Override
        public void flush() {
        }

        @Override
        public void close() {
        }
    };

    @BeforeEach
    void listen() {
        logger.addHandler(recorder);
    }

    @AfterEach
    void stopListening() {
        logger.removeHandler(recorder);
    }

    @Test
    void cargaUnaImagenIncluida() {
        assertNotNull(SpriteLoader.load("/img/fuel.png"));
        assertTrue(records.isEmpty());
    }

    @Test
    void unRecursoQueFaltaDaNullYDejaUnAviso() {
        assertNull(SpriteLoader.load("/img/no-existe.png"));

        assertWarningAbout("/img/no-existe.png");
    }

    @Test
    void unArchivoQueNoEsImagenDaNullYDejaUnAviso() {
        assertNull(SpriteLoader.load("/img/danado.png"));

        assertWarningAbout("/img/danado.png");
    }

    private void assertWarningAbout(String path) {
        assertEquals(1, records.size());
        assertEquals(Level.WARNING, records.get(0).getLevel());
        assertTrue(records.get(0).getMessage().contains(path));
    }
}
