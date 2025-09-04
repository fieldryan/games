/**
 * State machine for direction control
 */
public enum Direction {

    Up(0, -1){
      Direction left(){return Left;}
      Direction right(){return Right;}
    },
    Down(0, 1)  {
        Direction left(){return Left;}
        Direction right(){return Right;}
    },
    Left(-1, 0){
        Direction up(){return Up;}
        Direction down(){return Down;}
    },
    Right(1, 0){
        Direction up(){return Up;}
        Direction down(){return Down;}
    };

    private final int dx;
    private final int dy;
    Direction(int dx, int dy){
        this.dx = dx;
        this.dy = dy;
    }
    int dx(){return dx;}
    int dy(){return dy;}

    Direction left(){return this;}
    Direction right(){return this;}
    Direction up(){return this;}
    Direction down(){return this;}


    public Direction opposite() {
        return switch (this) {
            case Up -> Down;
            case Down -> Up;
            case Left -> Right;
            case Right -> Left;
        };
    }
}
