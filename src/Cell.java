import java.awt.*;

public record Cell(int x, int y, Color col) {
    public void draw(Graphics g){
        int cellSize = 20;
        g.setColor(col);
        g.fillRect(x*cellSize, y*cellSize, cellSize, cellSize);
    }
}
