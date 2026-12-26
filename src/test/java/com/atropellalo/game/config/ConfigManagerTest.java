package com.atropellalo.game.config;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConfigManagerTest {

    @Test
    void unValorIlegibleSeReemplazaPorElValorPorDefecto() throws IOException {
        ConfigManager config = load("masterVolume=\nweaponVolume=NaN\nmusicVolume=abc\n");

        assertEquals(1.0f, config.getMasterVolume());
        assertEquals(0.7f, config.getWeaponVolume());
        assertEquals(0.5f, config.getMusicVolume());
    }

    @Test
    void losVolumenesQuedanEntreCeroYUno() throws IOException {
        ConfigManager config = load("masterVolume=7\nweaponVolume=-3\nmusicVolume=Infinity\n");

        assertEquals(1.0f, config.getMasterVolume());
        assertEquals(0.0f, config.getWeaponVolume());
        assertEquals(1.0f, config.getMusicVolume());
    }

    @Test
    void unArchivoConUnaSecuenciaRotaNoImpideCargar() throws IOException {
        ConfigManager config = load("musicVolume=\\uZZZZ\n");

        assertEquals(0.5f, config.getMusicVolume());
    }

    // user.home apunta a target/test-home durante las pruebas
    private static ConfigManager load(String content) throws IOException {
        Path home = Files.createDirectories(Path.of(System.getProperty("user.home")));
        Path dir = Files.createTempDirectory(home, "config");
        Files.writeString(dir.resolve("atropellalo.config"), content);
        return new ConfigManager(dir.toFile());
    }
}
