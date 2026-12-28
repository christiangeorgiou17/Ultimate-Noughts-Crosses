package Game;

import Game.Utils.Position;

import javax.swing.*;
import java.awt.*;

public class MacroBoard extends Board {

    private final MiniBoard[][] boards = new MiniBoard[3][3];

    public MacroBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                MiniBoard miniBoard = new MiniBoard();

                miniBoard.setPosition(row, col);
                boards[row][col] = miniBoard;
                boardPanel.add(miniBoard.getBoardPanel());
            }
        }
    }

    public MiniBoard findMiniBoard(Position position) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (getBoards()[row][col].getPosition().equals(position)) {
                    return getBoards()[row][col];
                }
            }
        }
        return new MiniBoard();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public MiniBoard[][] getBoards() {
        return boards;
    }
}
