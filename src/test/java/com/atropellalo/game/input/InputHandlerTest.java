package com.atropellalo.game.input;

import org.junit.jupiter.api.Test;

import javax.swing.JPanel;
import java.awt.event.KeyEvent;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InputHandlerTest {

    private final InputHandler input = new InputHandler();

    @Test
    void lasFlechasMuevenIgualQueWASD() {
        press(KeyEvent.VK_LEFT);
        press(KeyEvent.VK_DOWN);
        assertEquals(-1, input.getHorizontalDirection());
        assertEquals(1, input.getVerticalDirection());

        release(KeyEvent.VK_LEFT);
        release(KeyEvent.VK_DOWN);
        press(KeyEvent.VK_RIGHT);
        press(KeyEvent.VK_UP);
        assertEquals(1, input.getHorizontalDirection());
        assertEquals(-1, input.getVerticalDirection());
    }

    @Test
    void soltarUnaFlechaNoSueltaLaLetraEquivalente() {
        press(KeyEvent.VK_D);
        press(KeyEvent.VK_RIGHT);

        release(KeyEvent.VK_RIGHT);

        assertEquals(1, input.getHorizontalDirection());
    }

    private void press(int keyCode) {
        input.keyPressed(event(KeyEvent.KEY_PRESSED, keyCode));
    }

    private void release(int keyCode) {
        input.keyReleased(event(KeyEvent.KEY_RELEASED, keyCode));
    }

    private static KeyEvent event(int type, int keyCode) {
        return new KeyEvent(new JPanel(), type, 0, 0, keyCode, KeyEvent.CHAR_UNDEFINED);
    }
}
