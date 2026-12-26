package com.atropellalo.game.input;

import com.atropellalo.game.debug.DebugManager;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Set;

/**
 * Maneja la entrada del teclado para el control del jugador.
 * Captura WASD y las flechas para movimiento.
 */
public class InputHandler implements KeyListener {
    
    private static final Set<Integer> MOVEMENT_KEYS = Set.of(
        KeyEvent.VK_W, KeyEvent.VK_A, KeyEvent.VK_S, KeyEvent.VK_D,
        KeyEvent.VK_UP, KeyEvent.VK_LEFT, KeyEvent.VK_DOWN, KeyEvent.VK_RIGHT);
    
    // Cada tecla por separado: soltar una flecha no suelta la letra equivalente
    private final Set<Integer> pressedKeys = new HashSet<>();
    private DebugManager debugManager;
    
    /**
     * Establece el DebugManager para verificar si la consola está activa.
     */
    public void setDebugManager(DebugManager debugManager) {
        this.debugManager = debugManager;
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        
        // No procesar teclas de debug (F1, F3) para que GamePanel las maneje
        if (key == KeyEvent.VK_F1 || key == KeyEvent.VK_F3) {
            return;
        }
        
        // No procesar movimiento si la consola está visible
        if (debugManager != null && debugManager.isConsoleVisible()) {
            return;
        }
        
        if (MOVEMENT_KEYS.contains(key)) {
            pressedKeys.add(key);
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        // Siempre procesar keyReleased para evitar que las teclas se queden "pegadas"
        pressedKeys.remove(e.getKeyCode());
    }
    
    /**
     * Suelta todas las teclas. Se usa cuando el panel deja de recibir el teclado,
     * porque entonces los keyReleased no llegan.
     */
    public void releaseAll() {
        pressedKeys.clear();
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
        // No se utiliza
    }
    
    /**
     * Obtiene la dirección horizontal del movimiento.
     * @return -1 (izquierda), 0 (sin movimiento), 1 (derecha)
     */
    public int getHorizontalDirection() {
        int direction = 0;
        if (isPressed(KeyEvent.VK_A, KeyEvent.VK_LEFT)) direction -= 1;
        if (isPressed(KeyEvent.VK_D, KeyEvent.VK_RIGHT)) direction += 1;
        return direction;
    }
    
    /**
     * Obtiene la dirección vertical del movimiento.
     * @return -1 (arriba), 0 (sin movimiento), 1 (abajo)
     */
    public int getVerticalDirection() {
        int direction = 0;
        if (isPressed(KeyEvent.VK_W, KeyEvent.VK_UP)) direction -= 1;
        if (isPressed(KeyEvent.VK_S, KeyEvent.VK_DOWN)) direction += 1;
        return direction;
    }
    
    private boolean isPressed(int letter, int arrow) {
        return pressedKeys.contains(letter) || pressedKeys.contains(arrow);
    }
}
