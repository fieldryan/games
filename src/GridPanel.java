import javax.swing.*;
import java.awt.*;

public class GridPanel extends JPanel {
    private final Cells cells = new Cells();
    private final Snake snake = new Snake(Direction.Right, 5, 5);
    private Cell fruit;

    public GridPanel() {
        fruit = newFruit();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // draw grid
        for (int x = 0; x < 16; x++) {
            for (int y = 0; y < 16; y++) {
                cells.get(x, y).draw(g);
            }
        }
        // draw snake
        for (Cell c : snake.getBody()) {
            c.draw(g);
        }

        if(fruit != null) {
            fruit.draw(g);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(16 * 20, 16 * 20);
    }


    private Cell newFruit(){
        int randX = (int)(16 * Math.random());
        int randY =  (int)(16 * Math.random());
        for(Cell cell: snake.getBody()){
            if(cell.x() == randX && cell.y() == randY){
                return newFruit();
            }
        }
        return new Cell(randX, randY, Color.green);
    }


    public void reset(){
        snake.reset(Direction.Right, 5, 5);
        fruit = newFruit();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            GridPanel panel = new GridPanel();
            frame.add(panel);
            frame.pack();
            frame.setVisible(true);

            frame.addKeyListener(new Controller(panel.snake));

            new Timer(200, e -> {
                var snake = panel.snake;snake.ping();
                if(snake.checkSelfCollision()) {panel.reset();}

                if(snake.getHead().x() < 0 || snake.getHead().x() >= 16 ||
                    snake.getHead().y() < 0 || snake.getHead().y() >= 16) {panel.reset();}

                if (snake.getHead().x() == panel.fruit.x() && snake.getHead().y() == panel.fruit.y()) {
                    snake.ateFood();
                    panel.fruit = panel.newFruit();
                }

                panel.repaint();
            }).start();
        });
    }
}
