

import javax.swing.*;
import java.awt.*;
import java.util.Random;

class Single extends Game {
    private Random random;

    Single(int size, JButton[][] buttons) {
        super(size, buttons);
        this.random = new Random();
    }

    private void aiMove() {
        int aiRow = -1;
        int aiCol = -1;


        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if ((i == 0 || i == size - 1 || j == 0 || j == size - 1) && state[i][j] == 0) {
                    aiRow = i;
                    aiCol = j;
                    break;
                }
            }

        }

        if (aiRow != -1) {
            setState(aiRow, aiCol, 2, true);
            moveMade = true;
            disableAllButtons();
            enableMoveButtons();

            int moveDirection = random.nextInt(4);
            switch (moveDirection) {
                case 0:
                    moveTop();
                    break;
                case 1:
                    moveDown();
                    break;
                case 2:
                    moveRight();
                    break;
                case 3:
                    moveLeft();
                    break;
            }
        }
    }

    @Override
    public void endTurn() {
        super.endTurn();

        if (!playerXTurn) {
            aiMove();
        }
    }


}
