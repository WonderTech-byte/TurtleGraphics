package turtle;

public class Position {

    private int row;
    private int column;


    public Position(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public void increaseColumnBy(int number) {
        if(column + number > 20) column = 20;
        else column += number;

    }

    public void increaseRowBy(int number) {
       if(row + number > 20) row = 20;
        else row += number;
    }

    public void decreaseColumnBy(int number) {
        if(column - number < 0) column = 0;
        else column -= number;
    }

    public void decreaseRowBy(int number) {
        if(row - number < 0) row = 0;
        else row -= number;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Position position){
            return row == position.row && column == position.column;
        }return  false;
    }

    @Override
    public String toString() {
        return "Position [row=" + row + ", column=" + column + "]";
    }
}
