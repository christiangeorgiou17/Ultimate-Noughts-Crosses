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

    public void activateAllMiniBoards() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (! getBoards()[row][col].checkWin()) {
                    getBoards()[row][col].setActive(true);
                    getBoards()[row][col].selectBoard();
                } else {
                    getBoards()[row][col].setActive(false);
                    getBoards()[row][col].unselectBoard();
                }
            }
        }
    }

    public void deactivateAllMiniBoards() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                getBoards()[row][col].setActive(false);
                getBoards()[row][col].unselectBoard();
            }
        }
    }

    public boolean checkWin() {
        for (int index = 0; index < 3; index ++) {
            char col0 = getBoards()[index][0].getWinner();
            char col1 = getBoards()[index][1].getWinner();
            char col2 = getBoards()[index][2].getWinner();
            if ((col0 == col1 && col0 == col2) && (col0 != '\u0000' && col1 != '\u0000' && col2 != '\u0000')) {
                Player.endGame(col0);
                return true;
            }
            char row0 = getBoards()[0][index].getWinner();
            char row1 = getBoards()[1][index].getWinner();
            char row2 = getBoards()[2][index].getWinner();
            if ((row0 == row1 && row0 == row2) && (row0 != '\u0000' && row1 != '\u0000' && row2 != '\u0000')) {
                Player.endGame(row0);
                return true;
            }
        }
        char corner0 = getBoards()[0][0].getWinner();
        char corner1 = getBoards()[1][1].getWinner();
        char corner2 = getBoards()[2][2].getWinner();
        if ((corner0 == corner1 && corner0 == corner2) && (corner0 != '\u0000' && corner1 != '\u0000' && corner2 != '\u0000')) {
            Player.endGame(corner0);
            return true;
        }
        char corner3 = getBoards()[2][0].getWinner();
        char corner4 = getBoards()[0][2].getWinner();
        if ((corner3 == corner1 && corner3 == corner4) && (corner1 != '\u0000' && corner3 != '\u0000' && corner4 != '\u0000')) {
            Player.endGame(corner3);
            return true;
        }
        return false;
    }

    public void resetAll() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                getBoards()[row][col].resetBoard();
            }
        }
        MiniBoard startingBoard = findMiniBoard(new Position(1, 1));
        startingBoard.setActive(true);
        startingBoard.selectBoard();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public MiniBoard[][] getBoards() {
        return boards;
    }
}
