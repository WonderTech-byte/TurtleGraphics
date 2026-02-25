package turtle;

public class SketchBoard {
    private boolean [][] board;
    private Turtle turtle;

    public SketchBoard() {
        this.board = new boolean[20][20];
        this.turtle = new Turtle();

    }

    public Position getCurrentPosition() {
        return turtle.getCurrentPosition();
    }

    public Turtle getTurtle() {
        return turtle;
    }

    public boolean[][] currentBoardPosition() {
        int row = turtle.getCurrentPosition().getRow();
        int column = turtle.getCurrentPosition().getColumn();
        if(!turtle.penIsUp()) board[row][column] = true;
        return  board;
    }

    public void moveForward(int steps) {
        for (int i = 0; i < steps; i++) {
            switch (turtle.getCurrentDirection()) {
                case EAST -> turtle.increaseColumnBy(1);
                case WEST -> turtle.decreaseColumnBy(1);
                case SOUTH -> turtle.increaseRowBy(1);
                case NORTH -> turtle.decreaseRowBy(1);
            }
            currentBoardPosition();
        }
    }

    public void displayBoard() {
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (board[row][column]) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }

    public boolean[][] getBoard() {
        return board;
    }

}
