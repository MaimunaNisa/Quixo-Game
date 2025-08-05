import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Quixoo {
    private static String playerName;
    private static String player1Name;
    private static String player2Name;

    public static void main(String[] args) {
        {
            JFrame frame = new JFrame("Quixo Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 800);
            frame.setLocationRelativeTo(null);



            JButton startButton = new JButton("Start Game");
            startButton.addActionListener((ActionEvent e) ->{
                JFrame playerFrame = new JFrame("Player Selection");
                playerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                playerFrame.setSize(800, 800);
                playerFrame.setLocationRelativeTo(frame);


                JButton singlePlayerButton  = new JButton("Single Player");
                singlePlayerButton.addActionListener((ActionEvent e1) -> {
                    playerName = JOptionPane.showInputDialog(playerFrame, "Enter player name:");
                    if (playerName != null && !playerName.isEmpty()) {
                        startSinglePlayerGame(playerFrame);
                    } else {
                        JOptionPane.showMessageDialog(playerFrame, "Invalid player name!");
                    }
                });

                JButton twoPlayerButton = new JButton("Two Player");

                twoPlayerButton.addActionListener((ActionEvent e12) -> {
                    player1Name = JOptionPane.showInputDialog(playerFrame, "Enter Player 1 name:");
                    if (player1Name != null && !player1Name.isEmpty()) {
                        player2Name = JOptionPane.showInputDialog(playerFrame, "Enter Player 2 name:");
                        if (player2Name != null && !player2Name.isEmpty()) {
                            JOptionPane.showMessageDialog(playerFrame, "Player1: " + getPlayer1Name() + " and Player2: " + getPlayer2Name());
                            JOptionPane.showMessageDialog(null, player2Name + " will go first with X.\n" + player1Name + " will go second with O.", "Game Start", JOptionPane.INFORMATION_MESSAGE);


                            startTwoPlayerGame(playerFrame);
                        } else {
                            JOptionPane.showMessageDialog(playerFrame, "Invalid Player 2 name!");
                        }
                    } else {
                        JOptionPane.showMessageDialog(playerFrame, "Invalid Player 1 name!");
                    }
                });

                JPanel panel = new JPanel();
                panel.add(singlePlayerButton);
                panel.add(twoPlayerButton);
                playerFrame.add(panel);
                playerFrame.setVisible(true);
            });

            frame.add(startButton, BorderLayout.CENTER);
            frame.setVisible(true);
        };
    }

    private static void startSinglePlayerGame(JFrame frame) {
        QuixoGame game = new QuixoGame(true);
        startGame(frame, game);
    }

    private static void startTwoPlayerGame(JFrame frame) {
        QuixoGame game = new QuixoGame(false);
        startGame(frame, game);
    }

    private static void startGame(JFrame frame, QuixoGame game) {
        frame.getContentPane().removeAll();
        frame.add(game, BorderLayout.CENTER);
        frame.revalidate();
        frame.repaint();
    }

    public static String getPlayer1Name() {
        return player1Name;
    }

    public static void setPlayer1Name(String player1Name) {
        Quixoo.player1Name = player1Name;
    }
    public static String getPlayer2Name() {
        return player2Name;
    }

    public static void setPlayer2Name(String player2Name) {
        Quixoo.player2Name = player2Name;
    }
}
