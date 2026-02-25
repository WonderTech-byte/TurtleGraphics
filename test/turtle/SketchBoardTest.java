package turtle;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SketchBoardTest {

    SketchBoard board;

    @BeforeEach
    public void setUp() {
        board = new SketchBoard();
    }

    @Test
    public void test_get_current_position() {
        Position position = new Position(0,0);
        Position boardCurrentPosition =  board.getCurrentPosition();
        assertEquals(position, boardCurrentPosition);
    }

    @Test
    public void test_right_move_when_facing_EAST_move_to_next_index() {
        assertEquals(Direction.EAST, board.getTurtle().getCurrentDirection());
        board.getTurtle().moveRight();
        assertEquals(Direction.SOUTH, board.getTurtle().getCurrentDirection());

        Position position =  new Position(0,0);
        assertEquals(position, board.getCurrentPosition());
        assertTrue(board.getTurtle().penIsUp());


        position =  new Position(4,0);
        board.getTurtle().increaseRowBy(4);
        assertEquals(position, board.getCurrentPosition());

        assertFalse(board.currentBoardPosition()[4][0]);
        board.getTurtle().movePenDown();
        assertTrue(board.currentBoardPosition()[4][0]);
    }

    @Test
    public void test_right_move_when_facing_SOUTH_move_to_next_index() {
        assertEquals(Direction.EAST, board.getTurtle().getCurrentDirection());
        board.getTurtle().moveRight();
        assertEquals(Direction.SOUTH, board.getTurtle().getCurrentDirection());

        Position position =  new Position(4,4);
        board.getTurtle().increaseRowBy(4);
        board.getTurtle().increaseColumnBy(4);
        assertEquals(position, board.getCurrentPosition());
        assertTrue(board.getTurtle().penIsUp());

        board.getTurtle().moveRight();
        assertEquals(Direction.WEST, board.getTurtle().getCurrentDirection());

        position =  new Position(3,4);
        assertEquals(position, board.getCurrentPosition());


        assertFalse(board.currentBoardPosition()[4][0]);
        board.getTurtle().movePenDown();
        assertTrue(board.currentBoardPosition()[4][0]);
    }

}
