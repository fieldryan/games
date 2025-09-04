import java.awt.event.KeyEvent;

public class Controller extends Keys{
    Controller(Snake s){
        setAction(keyBinds.moveUp.getKeyCode(), () -> s.setDirection(Direction.Up));
        setAction(keyBinds.moveDown.getKeyCode(), () -> s.setDirection(Direction.Down));
        setAction(keyBinds.moveLeft.getKeyCode(), () -> s.setDirection(Direction.Left));
        setAction(keyBinds.moveRight.getKeyCode(), () -> s.setDirection(Direction.Right));
    }
}
