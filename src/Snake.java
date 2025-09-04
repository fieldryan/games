import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Snake {

    Direction direction;
    int size = 4;
    List<Cell> cells = new ArrayList<>();

    public Snake(Direction direction, int startX, int startY) {
        cells.add(new Cell(startX, startY, Color.darkGray));
        this.direction = direction;
    }


    public Cell getHead(){return cells.get(0);}
    public List<Cell> getBody(){return cells;}

    public void ateFood(){size++;}
    public void setDirection(Direction newDir){
        if(newDir != direction.opposite()) this.direction = newDir;
    }


    public void ping(){
        Cell head = getHead();
        int newX = head.x() + direction.dx();
        int newY = head.y() + direction.dy();

        cells.add(0, new Cell(newX, newY, Color.DARK_GRAY));
        while(cells.size() > size){
            cells.remove(cells.size()-1);
        }
    }

    public boolean checkSelfCollision() {
        Cell head = getHead();
        return cells.stream().skip(1)
                .anyMatch(c -> c.x() == head.x() && c.y() == head.y());
    }

    public void reset(Direction dir, int startX, int startY) {
        direction = dir;
        size = 4;
        cells.clear();
        cells.add(new Cell(startX, startY, Color.DARK_GRAY));
    }
}


