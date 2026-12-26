package com.atropellalo.game.ui;

import com.atropellalo.game.sound.FakeAudio;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OptionsPanelTest {

    @Test
    void elControlDeArmasSeResaltaDondeEstaDibujado() {
        try (FakeAudio audio = new FakeAudio()) {
            audio.sound().setWeaponVolume(0.9f);
            OptionsPanel panel = new OptionsPanel(1280, 720);
            panel.setSize(1280, 720);
            // Centro del control con el volumen al 90 %
            int handleX = 440 + 360;
            int handleY = 290;

            panel.dispatchEvent(new MouseEvent(panel, MouseEvent.MOUSE_MOVED, 0, 0, handleX, handleY, 0, false));

            BufferedImage canvas = new BufferedImage(1280, 720, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = canvas.createGraphics();
            panel.paint(g2d);
            g2d.dispose();
            Color highlighted = new Color(180, 80, 80);
            assertEquals(highlighted.getRGB(), canvas.getRGB(handleX, handleY));
        }
    }
}
