
import turtle.SketchBoard;

import java.util.Scanner;

public class Main{

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        SketchBoard sketchBoard = new SketchBoard();

        boolean running = true;

        while (running) {

            System.out.println("""
                    
                    Enter Command:
                    1 - Pen Up
                    2 - Pen Down
                    3 - Turn Right
                    4 - Turn Left
                    5 - Move Forward
                    6 - Display Board
                    9 - End
                    """);

            int command = input.nextInt();

            switch (command) {

                case 1 -> sketchBoard.getTurtle().movePenUp();

                case 2 -> sketchBoard.getTurtle().movePenDown();

                case 3 -> sketchBoard.getTurtle().moveRight();

                case 4 -> sketchBoard.getTurtle().moveLeft();

                case 5 -> {
                    System.out.print("Enter number of steps: ");
                    int steps = input.nextInt();
                    sketchBoard.moveForward(steps);
                }

                case 6 -> sketchBoard.displayBoard();

                case 9 -> {
                    running = false;
                    System.out.println("Program ended.");
                }

                default -> System.out.println("Invalid command.");
            }
        }

        input.close();
    }
}