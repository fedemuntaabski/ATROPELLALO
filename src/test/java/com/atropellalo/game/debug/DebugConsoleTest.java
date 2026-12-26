package com.atropellalo.game.debug;

import org.junit.jupiter.api.Test;

import javax.swing.JPanel;
import java.awt.event.KeyEvent;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DebugConsoleTest {

    @Test
    void lasTeclasNoEscribenEnLaSalidaEstandar() {
        DebugConsole console = new DebugConsole();
        console.toggle();
        PrintStream original = System.out;
        ByteArrayOutputStream written = new ByteArrayOutputStream();
        System.setOut(new PrintStream(written));
        try {
            // Tabulador dos veces: recorre las ramas de autocompletado
            press(console, KeyEvent.VK_TAB);
            press(console, KeyEvent.VK_TAB);
        } finally {
            System.setOut(original);
        }

        assertEquals("", written.toString());
    }

    private void press(DebugConsole console, int keyCode) {
        console.handleKeyPress(new KeyEvent(new JPanel(), KeyEvent.KEY_PRESSED, 0, 0, keyCode,
                KeyEvent.CHAR_UNDEFINED));
    }
}
