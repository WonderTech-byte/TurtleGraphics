package turtle;

public enum Direction {
    EAST("SOUTH", "NORTH"),
    SOUTH("WEST", "EAST"),
    WEST("NORTH", "SOUTH"),
    NORTH("EAST", "WEST"),;

    private String right;
    private String left;

    Direction(String right, String left) {
        this.right = right;
        this.left = left;
    }

    public Direction moveRight(){
        return Direction.valueOf(right);
    }


    public Direction moveLeft() {
        return Direction.valueOf(left);
    }

    
}
