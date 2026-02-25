package turtle;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TurtleClass {

    Turtle turtle;

    @BeforeEach
    void setup() {
        turtle =  new Turtle();
    }

    @Test
    public void test_penIsUp(){
        assertTrue(turtle.penIsUp());
    }

    @Test
    public void test_MovePenDown(){
        assertTrue(turtle.penIsUp());
        turtle.movePenDown();
        assertFalse(turtle.penIsUp());
    }

    @Test
    public void test_movePenUp(){
        assertTrue(turtle.penIsUp());
        turtle.movePenDown();
        assertFalse(turtle.penIsUp());
        turtle.movePenUp();
        assertTrue(turtle.penIsUp());
    }

    @Test
    public void test_move_right_while_facing_East(){
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
        turtle.moveRight();
        assertEquals(Direction.SOUTH,turtle.getCurrentDirection());
    }

    @Test
    public void test_move_right_while_facing_South(){
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
        turtle.moveRight();
        assertEquals(Direction.SOUTH,turtle.getCurrentDirection());
        turtle.moveRight();
        assertEquals(Direction.WEST,turtle.getCurrentDirection());
    }

    @Test
    public void test_move_right_while_facing_WEST(){
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
        turtle.moveRight();
        turtle.moveRight();
        assertEquals(Direction.WEST,turtle.getCurrentDirection());
        turtle.moveRight();
        assertEquals(Direction.NORTH,turtle.getCurrentDirection());
    }

    @Test
    public void test_move_right_while_facing_NORTH(){
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
        turtle.moveRight();
        turtle.moveRight();
        turtle.moveRight();
        assertEquals(Direction.NORTH,turtle.getCurrentDirection());
        turtle.moveRight();
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
    }

    @Test
    public void test_move_left_from_EAST(){
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
        turtle.moveLeft();
        assertEquals(Direction.NORTH,turtle.getCurrentDirection());
    }

    @Test
    public void test_move_left_from_NORTH(){
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
        turtle.moveLeft();
        assertEquals(Direction.NORTH,turtle.getCurrentDirection());
        turtle.moveLeft();
        assertEquals(Direction.WEST,turtle.getCurrentDirection());
    }

    @Test
    public void test_move_left_from_WEST(){
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
        turtle.moveLeft();
        turtle.moveLeft();
        assertEquals(Direction.WEST,turtle.getCurrentDirection());
        turtle.moveLeft();
        assertEquals(Direction.SOUTH,turtle.getCurrentDirection());
    }

    @Test
    public void test_move_left_from_SOUTH(){
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
        turtle.moveLeft();
        turtle.moveLeft();
        turtle.moveLeft();
        assertEquals(Direction.SOUTH,turtle.getCurrentDirection());
        turtle.moveLeft();
        assertEquals(Direction.EAST,turtle.getCurrentDirection());
    }

    @Test
    public void text_current_Position(){
        Position position = new Position(0,0);
        assertEquals(position, turtle.getCurrentPosition());
    }

    @Test
    public void text_increase_in_column(){
        Position position = new Position(0,0);
        assertEquals(position, turtle.getCurrentPosition());
        turtle.increaseColumnBy(3);
        position = new Position(0,3);
        assertEquals(position, turtle.getCurrentPosition());
    }

    @Test
    public void text_increase_in_row(){
        Position position = new Position(0,0);
        assertEquals(position, turtle.getCurrentPosition());
        turtle.increaseRowBy(3);
        position = new Position(3,0);
        assertEquals(position, turtle.getCurrentPosition());
    }


    @Test
    public void text_decrease_in_column(){
        Position position = new Position(0,0);
        assertEquals(position, turtle.getCurrentPosition());
        turtle.increaseColumnBy(18);
        turtle.decreaseColumnBy(3);
        turtle.increaseRowBy(3);
        position = new Position(3,15);
        assertEquals(position, turtle.getCurrentPosition());
    }


    @Test
    public void text_decrease_in_row(){
        Position position = new Position(0,0);
        assertEquals(position, turtle.getCurrentPosition());
        turtle.increaseRowBy(18);
        turtle.decreaseRowBy(10);
        turtle.increaseColumnBy(3);
        position = new Position(8,3);
        assertEquals(position, turtle.getCurrentPosition());
    }

    @Test
    public void test_that_rows_and_column_cannot_me_more_than_20(){
        Position position = new Position(0,0);
        assertEquals(position, turtle.getCurrentPosition());
        position = new Position(20,20);
        turtle.increaseColumnBy(30);
        turtle.increaseRowBy(40);
        assertEquals(position, turtle.getCurrentPosition());
    }

    @Test
    public void test_that_rows_and_column_cannot_me_less_than_0(){
        Position position = new Position(0,0);
        assertEquals(position, turtle.getCurrentPosition());
        position = new Position(20,20);
        turtle.increaseColumnBy(30);
        turtle.increaseRowBy(40);
        assertEquals(position, turtle.getCurrentPosition());
        turtle.decreaseColumnBy(30);
        turtle.decreaseRowBy(40);
        position = new Position(0,0);
        assertEquals(position, turtle.getCurrentPosition());
    }


}
