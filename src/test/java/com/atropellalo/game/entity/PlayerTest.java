package com.atropellalo.game.entity;

import com.atropellalo.game.config.GameConfig;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerTest {

    @Test
    void sinSpriteSeDibujaElReemplazo() {
        Player player = new Player(10, 10, null);
        BufferedImage canvas = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = canvas.createGraphics();

        player.setMovement(1, 0);
        player.update(0.016f);
        player.render(g2d);
        g2d.dispose();

        int center = 10 + GameConfig.PLAYER_SIZE / 2;
        assertEquals(Color.RED.getRGB(), canvas.getRGB(center, center));
    }

    @Test
    void laExperienciaSobranteSubeTodosLosNivelesQueAlcanza() {
        Player player = new Player(500, 500);
        List<Integer> levels = new ArrayList<>();
        player.setLevelUpCallback(levels::add);

        player.addXP(800);

        assertEquals(List.of(2, 3, 4, 5, 6), levels);
        assertEquals(6, player.getLevel());
        assertEquals(144, player.getCurrentXP());
        assertEquals(244, player.getXpToNextLevel());
    }
}
