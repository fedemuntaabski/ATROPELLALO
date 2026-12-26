package com.atropellalo.game.ui;

import org.junit.jupiter.api.Test;

import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UpgradeMenuTest {

    private static final int WIDTH = 260;

    private final FontMetrics metrics = metrics();

    @Test
    void unTextoLargoSeRecortaSinDesordenarLasPalabras() {
        String text = "Daño explosivo en área sobre extraordinariamente numerosos enemigos y los más "
                + "cercanos a la camioneta en un radio muy amplio y por un buen rato";

        List<String> lines = UpgradeMenu.wrap(text, metrics, WIDTH);

        assertEquals(2, lines.size(), lines.toString());
        for (String line : lines) {
            assertTrue(metrics.stringWidth(line) <= WIDTH, line);
        }
        assertTrue(lines.get(1).endsWith("..."), lines.toString());
        String shown = String.join(" ", lines).replace("...", "");
        assertTrue(text.startsWith(shown), shown);
    }

    @Test
    void unTextoDeDosLineasConservaTodasLasPalabrasEnOrden() {
        String text = "Daño explosivo en área sobre el enemigo más cercano";
        // El ancho sale del propio texto: las fuentes cambian de un sistema a otro
        int width = metrics.stringWidth(text) * 3 / 4;

        List<String> lines = UpgradeMenu.wrap(text, metrics, width);

        assertEquals(2, lines.size(), lines.toString());
        assertEquals(text, String.join(" ", lines));
    }

    private static FontMetrics metrics() {
        Graphics2D g2d = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).createGraphics();
        return g2d.getFontMetrics(UpgradeMenu.OPTION_DESC_FONT);
    }
}
