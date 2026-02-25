package turtle;


public class Turtle {
    private boolean penIsUp = true;
    private Direction currentDirection = Direction.EAST;
    private Position currentPosition = new Position(0,0);


    public  void moveLeft() {
        currentDirection = currentDirection.moveLeft();
    }

    public boolean penIsUp() {
        return penIsUp;
    }

    public void movePenDown() {
        penIsUp =  false;
    }

    public void movePenUp() {
        penIsUp =   true;
    }

    public void moveRight() {
        currentDirection = currentDirection.moveRight();
    }


    public Direction getCurrentDirection() {
        return currentDirection;
    }

    public Position getCurrentPosition() {
        return currentPosition;
    }


    public void increaseColumnBy(int number) {
        currentPosition.increaseColumnBy(number);
    }

    public void increaseRowBy(int number) {
        currentPosition.increaseRowBy(number);
    }

    public void decreaseColumnBy(int number) {
        currentPosition.decreaseColumnBy(number);
    }

    public void decreaseRowBy(int number) {
        currentPosition.decreaseRowBy(number);
    }
}
