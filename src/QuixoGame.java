import javax.swing.*;
import java.awt.*;


public class QuixoGame extends JPanel {
    private static final int SIZE = 5;
    protected JButton[][] buttons = new JButton[SIZE][SIZE];
    private  Game game;
    private  boolean singlePlayerMode;

    public QuixoGame(boolean singlePlayerMode) {
        this.singlePlayerMode = singlePlayerMode;
        setLayout(new BorderLayout());

        JPanel board = new JPanel();
        board.setLayout(new GridLayout(SIZE, SIZE));

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setFont(new Font("Arial", Font.PLAIN, 30));
                buttons[i][j].setEnabled(i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1);
                board.add(buttons[i][j]);
            }
        }

        add(board, BorderLayout.CENTER);

        if (singlePlayerMode) {
            game = new Single(SIZE, buttons);
        } else {
            game = new Game(SIZE, buttons);
        }

        JButton button1 = new JButton("TOP");
        button1.addActionListener(e -> game.moveTop());
        JButton button2 = new JButton("DOWN");
        button2.addActionListener(e -> game.moveDown());
        JButton button3 = new JButton("RIGHT");
        button3.addActionListener(e -> game.moveRight());
        JButton button4 = new JButton("LEFT");
        button4.addActionListener(e -> game.moveLeft());

        add(button1, BorderLayout.NORTH);
        add(button2, BorderLayout.SOUTH);
        add(button3, BorderLayout.EAST);
        add(button4, BorderLayout.WEST);

        setVisible(true);
    }
}
