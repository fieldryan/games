import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;
import java.util.Map;

enum keyBinds{
    moveUp(KeyEvent.VK_W),
    moveDown(KeyEvent.VK_S),
    moveLeft(KeyEvent.VK_A),
    moveRight(KeyEvent.VK_D),
    swordLeft(KeyEvent.VK_O),
    swordRight(KeyEvent.VK_P);

    private final int keyCode;
    int getKeyCode() {return keyCode;}
    keyBinds(int keyCode){this.keyCode = keyCode;}
}

public class Keys implements KeyListener
{
    private final Map<Integer,Runnable> actionsPressed= new HashMap<>();

    public void setAction(int keyCode, Runnable onPressed){
        actionsPressed.put(keyCode, onPressed);
    }

    public void keyTyped(KeyEvent e) {}
    public void keyPressed(KeyEvent e) {
        assert SwingUtilities.isEventDispatchThread();
        actionsPressed.getOrDefault(e.getKeyCode(), ()->{}).run();
    }
    public void keyReleased(KeyEvent e) {}
}
