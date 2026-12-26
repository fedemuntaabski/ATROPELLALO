package com.atropellalo.game.sprite;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Carga las imágenes incluidas en el JAR.
 * Un recurso que falta o está dañado no detiene el juego.
 */
public final class SpriteLoader {

    private static final Logger LOGGER = Logger.getLogger(SpriteLoader.class.getName());

    private SpriteLoader() {
    }

    /**
     * Lee una imagen del classpath.
     * @param path Ruta del recurso, por ejemplo {@code /img/fuel.png}
     * @return La imagen, o null si no se puede cargar; quien dibuja usa entonces su reemplazo
     */
    public static BufferedImage load(String path) {
        try (InputStream stream = SpriteLoader.class.getResourceAsStream(path)) {
            if (stream == null) {
                LOGGER.warning("Falta el recurso " + path + ": se usa el reemplazo");
                return null;
            }
            BufferedImage image = ImageIO.read(stream);
            if (image == null) {
                LOGGER.warning("El recurso " + path + " no es una imagen: se usa el reemplazo");
            }
            return image;
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "No se pudo leer " + path + ": se usa el reemplazo", e);
            return null;
        }
    }
}
