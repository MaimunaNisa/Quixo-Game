
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Game {
    protected int size;
    protected JButton[][] buttons;
    protected int[][] state;
    protected boolean playerXTurn;
    protected boolean moveMade;
    protected int selectedRow;
    protected int selectedCol;

    Game(int size, JButton[][] buttons) {
        this.size = size;
        this.buttons = buttons;
        this.state = new int[size][size];
        this.playerXTurn = true; // X starts the game
        this.moveMade = false;
        this.selectedRow = -1;
        this.selectedCol = -1;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                state[i][j] = 0;
            }
        }

        initializeButtons();
    }


    public void setState(int row, int col, int s, boolean sel) {
        JButton btn = buttons[row][col];
        switch (s) {
            case 0:
                btn.setText("");
                break;
            case 1:
                btn.setText("X");
                break;
            case 2:
                btn.setText("O");
                break;
        }
        state[row][col] = s;
        btn.setBackground(sel ? Color.CYAN : null);
        if (sel) {
            selectedRow = row;
            selectedCol = col;
        }
    }


    private void initializeButtons() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                buttons[i][j].setEnabled(i == 0 || i == size - 1 || j == 0 || j == size - 1);
                buttons[i][j].addActionListener(new ButtonClickListener(i, j));
            }
        }
    }


    class ButtonClickListener implements ActionListener {
        private int row, col;

        ButtonClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        public void actionPerformed(ActionEvent e) {
            if (!moveMade && state[row][col] == 0) {
                if (playerXTurn) {
                    setState(row, col, 1, true);
                } else {
                    setState(row, col, 2, true);
                }
                moveMade = true;
                disableAllButtons();
                enableMoveButtons();
            }
        }
    }


    protected void disableAllButtons() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                buttons[i][j].setEnabled(false);
            }
        }
    }


    private void enableEdgeButtons() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i == 0 || i == size - 1 || j == 0 || j == size - 1) {
                    buttons[i][j].setEnabled(true);
                }
            }
        }
    }

    void enableMoveButtons() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                buttons[i][j].setEnabled(true);
            }
        }
    }



    private void disableMoveButtons() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                buttons[i][j].setEnabled(false);
            }
        }
    }


    public void moveTop() {
        if (moveMade) {
            int temp = state[selectedRow][selectedCol];
            for (int i= selectedRow; i > 0; i--) {
                setState(i, selectedCol,(state[i - 1][selectedCol]), false);
            }
            setState(0, selectedCol, temp, false);
            endTurn();
        }
    }

    public void moveDown() {
        if (moveMade) {
            int temp = state[selectedRow][selectedCol];
            for (int i=selectedRow;i < size-1 ; i++) {
                setState(i, selectedCol, (state[i+ 1][selectedCol]), false);
            }
            setState(size - 1, selectedCol, temp, false);
            endTurn();
        }
    }

    public void moveRight() {
        if (moveMade) {
            int temp = state[selectedRow][selectedCol];
            for (int i=selectedCol; i < size-1 ; i++) {
                setState(selectedRow, i, (state[selectedRow][i + 1]), false);
            }
            setState(selectedRow, size - 1, temp, false);
            endTurn();
        }
    }

    public void moveLeft() {
        if (moveMade) {
            int temp = state[selectedRow][selectedCol];
            for (int i= selectedCol ;i> 0; i--) {
                setState(selectedRow, i,(state[selectedRow][i - 1]), false);
            }
            setState(selectedRow, 0, temp, false);
            endTurn();
        }
    }


    public void endTurn() {
        moveMade = false;
        playerXTurn = !playerXTurn;
        disableMoveButtons();
        enableEdgeButtons();
        if (!checkWin()) {

            if (noPossibleMoves()) {
                JOptionPane.showMessageDialog(null, "Game Over! Nobody has won!");
                resetGame();
            }
        }
    }


    private boolean checkWin() {
        if (isWinningCondition()) {
            if(playerXTurn)
            {
                JOptionPane.showMessageDialog(null, "Player1: " + Quixoo.getPlayer1Name() + " wins");
            }
            else {
                JOptionPane.showMessageDialog(null, "Player2: " + Quixoo.getPlayer2Name() + "  wins");}

            resetGame();
            return true;
        }
        return false;
    }





    private boolean noPossibleMoves() {
        for (int i = 0; i < size; i++) {
            if (state[0][i] == 0 || state[size - 1][i] == 0 || state[i][0] == 0 || state[i][size - 1] == 0) {
                return false;
            }
        }
        return true;
    }


    public boolean isWinningCondition() {
        for (int i = 0; i < size; i++) {
            if (checkRow(i)) return true;
        }

        for (int j = 0; j < size; j++) {
            if (checkCol(j)) return true;
        }

        if (checkDiagonals()) return true;

        return false;
    }


    private boolean checkRow(int row) {
        int count = 1;
        int symbol = state[row][0];
        for (int col = 1; col < size; col++) {
            if (state[row][col] == symbol && symbol != 0) {
                count++;
                if (count == 5) return true;
            } else {
                symbol = state[row][col];
                count = 1;
            }
        }
        return false;
    }


    private boolean checkCol(int col) {
        int count = 1;
        int symbol = state[0][col];
        for (int row = 1; row < size; row++) {
            if (state[row][col] == symbol && symbol != 0) {
                count++;
                if (count == 5) return true;
            } else {
                symbol = state[row][col];
                count = 1;
            }
        }
        return false;
    }

    private boolean checkDiagonals() {

        for (int start = 0; start <= size - 5; start++) {
            for (int i = start; i <= size - 5 + start; i++) {
                int count = 1;
                int symbol = state[i][i];
                for (int j = i + 1; j < size; j++) {
                    if (state[j][j] == symbol && symbol != 0) {
                        count++;
                        if (count == 5) return true;
                    } else {
                        symbol = state[j][j];
                        count = 1;
                    }
                }
            }
        }


        for (int start = 0; start <= size - 5; start++) {
            for (int i = start; i <= size - 5 + start; i++) {
                int count = 1;
                int symbol = state[i][size - 1 - i];
                for (int j = i + 1; j < size; j++) {
                    if (state[j][size - 1 - j] == symbol && symbol != 0) {
                        count++;
                        if (count == 5) return true;
                    } else {
                        symbol = state[j][size - 1 - j];
                        count = 1;
                    }
                }
            }
        }

        return false;
    }


    public void resetGame() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                state[i][j] = 0;
                buttons[i][j].setText("");
                buttons[i][j].setEnabled(i == 0 || i == size - 1 || j == 0 || j == size - 1);
            }
        }
        playerXTurn = true;
        moveMade = false;
    }
}


