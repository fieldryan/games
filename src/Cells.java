import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Cells {
    int maxX = 16;
    int maxY = 16;
    private final List<List<Cell>> inner = new ArrayList<>();

    public Cells(){
        for(int x = 0; x < maxX; x++){
            var tmp = new ArrayList<Cell>();
            inner.add(tmp);
            for(int y = 0; y < maxY; y++){
                tmp.add(new Cell(x,y, Color.blue));
            }
        }
    }

    public Cell get(int x, int y){
        var isOut= x < 0 || y < 0 || x >= maxX || y >= maxY;
        if(isOut){return new Cell(x,y,Color.red);}
        var res = inner.get(x).get(y);
        assert res != null;
        return res;
    }
}
