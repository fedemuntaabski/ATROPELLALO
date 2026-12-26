package com.atropellalo.game.entity;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerTest {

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
