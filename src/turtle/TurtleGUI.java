package turtle;

import javax.swing.*;
import java.awt.*;

public class TurtleGUI extends JFrame {

    private SketchBoard sketchBoard = new SketchBoard();
    private DrawPanel drawPanel = new DrawPanel();

    private final Color backgroundColor = new Color(30, 30, 40);
    private final Color gridColor = new Color(60, 60, 80);
    private final Color drawColor = new Color(0, 200, 120);
    private final Color turtleColor = new Color(255, 80, 80);
    private final Color buttonColor = new Color(70, 130, 180);

    public TurtleGUI() {

        setTitle("✨ Turtle Graphics Studio");
        setSize(800, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(backgroundColor);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 3, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        buttonPanel.setBackground(backgroundColor);

        JButton penUp = createButton("Pen Up");
        JButton penDown = createButton("Pen Down");
        JButton turnRight = createButton("Turn Right");
        JButton turnLeft = createButton("Turn Left");
        JButton move = createButton("Move");
        JButton clear = createButton("Clear");

        buttonPanel.add(penUp);
        buttonPanel.add(penDown);
        buttonPanel.add(turnRight);
        buttonPanel.add(turnLeft);
        buttonPanel.add(move);
        buttonPanel.add(clear);

        add(buttonPanel, BorderLayout.SOUTH);
        add(drawPanel, BorderLayout.CENTER);

        // Button Actions

        penUp.addActionListener(e -> sketchBoard.getTurtle().movePenUp());

        penDown.addActionListener(e -> sketchBoard.getTurtle().movePenDown());

        turnRight.addActionListener(e -> sketchBoard.getTurtle().moveRight());

        turnLeft.addActionListener(e -> sketchBoard.getTurtle().moveLeft());

        move.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter number of steps:");
            if (input != null) {
                int steps = Integer.parseInt(input);
                sketchBoard.moveForward(steps);
                drawPanel.repaint();
            }
        });

        clear.addActionListener(e -> {
            sketchBoard = new SketchBoard(); // reset board
            drawPanel.repaint();
        });
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(buttonColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return button;
    }

    class DrawPanel extends JPanel {

        public DrawPanel() {
            setBackground(backgroundColor);
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            boolean[][] board = sketchBoard.getBoard();

            int cellSize = 25;

            for (int row = 0; row < board.length; row++) {
                for (int col = 0; col < board[row].length; col++) {

                    int x = col * cellSize;
                    int y = row * cellSize;

                    // Fill drawn cells
                    if (board[row][col]) {
                        g.setColor(drawColor);
                        g.fillRect(x, y, cellSize, cellSize);
                    }

                    // Draw grid
                    g.setColor(gridColor);
                    g.drawRect(x, y, cellSize, cellSize);
                }
            }

            // Draw Turtle Position
            Position pos = sketchBoard.getTurtle().getCurrentPosition();
            g.setColor(turtleColor);
            g.fillOval(
                    pos.getColumn() * cellSize + 5,
                    pos.getRow() * cellSize + 5,
                    cellSize - 10,
                    cellSize - 10
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TurtleGUI gui = new TurtleGUI();
            gui.setVisible(true);
        });
    }
}