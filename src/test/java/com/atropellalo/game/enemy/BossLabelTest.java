package com.atropellalo.game.enemy;

import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertTrue;

class BossLabelTest {

    /** Color del borde de la barra de vida de los jefes. */
    private static final int BAR_BORDER = new Color(218, 165, 32).getRGB();

    @Test
    void laBarraDelAplastadorQuedaPorEncimaDelSprite() {
        BruiserBoss boss = new BruiserBoss(400, 400);
        BufferedImage spriteOnly = canvas();
        Graphics2D g2d = spriteOnly.createGraphics();
        boss.renderWithAnimation(g2d, boss.calculateScale());
        g2d.dispose();

        BufferedImage complete = canvas();
        g2d = complete.createGraphics();
        boss.render(g2d);
        g2d.dispose();

        int spriteTop = firstRow(spriteOnly);
        int barBottom = lastRowWith(complete, BAR_BORDER);
        assertTrue(barBottom >= 0, "no se dibujó la barra");
        assertTrue(barBottom < spriteTop, "la barra llega a la fila " + barBottom + " y el sprite empieza en la " + spriteTop);
    }

    private BufferedImage canvas() {
        return new BufferedImage(900, 900, BufferedImage.TYPE_INT_ARGB);
    }

    private int firstRow(BufferedImage image) {
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if ((image.getRGB(x, y) >>> 24) > 32) {
                    return y;
                }
            }
        }
        throw new AssertionError("no se dibujó el sprite");
    }

    private int lastRowWith(BufferedImage image, int rgb) {
        for (int y = image.getHeight() - 1; y >= 0; y--) {
            int matches = 0;
            for (int x = 0; x < image.getWidth(); x++) {
                if (image.getRGB(x, y) == rgb) {
                    matches++;
                }
            }
            // Una fila del borde es continua; las letras del nombre no llegan a tantos píxeles seguidos
            if (matches > 70) {
                return y;
            }
        }
        return -1;
    }
}
