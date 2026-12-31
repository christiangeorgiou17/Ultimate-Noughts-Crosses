
package Game;

import Game.Utils.Position;

import javax.swing.*;
import java.awt.*;

public class MiniBoard extends Board {

    private final Cell[][] cells = new Cell[3][3];
    private final Color boardGapColour = new Color(35, 35, 35);

    private Position position;

    private boolean active = false;
    private boolean complete = false;
    private char winner;

    public MiniBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Cell cell = new Cell(new Position(row, col), this);
                drawBoarder(cell.getButton(), row, col);

                cells[row][col] = cell;
                boardPanel.add(cell.getButton());
            }
        }
        boardPanel.setBorder(BorderFactory.createLineBorder(getBoardGapColour(), getBorderThickness()));
    }

    public void selectBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                getCells()[row][col].inSelectedBoard();
            }
        }
    }
    public void unselectBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                getCells()[row][col].inUnselectedBoard();
            }
        }
    }
    public void xWonBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                getCells()[row][col].inXBoard();
            }
        }
    }
    public void oWonBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                getCells()[row][col].inOBoard();
            }
        }
    }

    public void colourWonBoard(char winner) {
        switch(winner) {
            case 'X':
                xWonBoard();
                break;
            case 'O':
                oWonBoard();
                break;
        }
    }

    public boolean checkWin() {
        for (int index = 0; index < 3; index ++) {
            char col0 = getCells()[index][0].getContent();
            char col1 = getCells()[index][1].getContent();
            char col2 = getCells()[index][2].getContent();
            if ((col0 == col1 && col0 == col2) && (col0 != '\u0000' && col1 != '\u0000' && col2 != '\u0000')) {
                setWinner(col0);
                return true;
            }
            char row0 = getCells()[0][index].getContent();
            char row1 = getCells()[1][index].getContent();
            char row2 = getCells()[2][index].getContent();
            if ((row0 == row1 && row0 == row2) && (row0 != '\u0000' && row1 != '\u0000' && row2 != '\u0000')) {
                setWinner(row0);
                return true;
            }
        }
        char corner0 = getCells()[0][0].getContent();
        char corner1 = getCells()[1][1].getContent();
        char corner2 = getCells()[2][2].getContent();
        if ((corner0 == corner1 && corner0 == corner2) && (corner0 != '\u0000' && corner1 != '\u0000' && corner2 != '\u0000')) {
            setWinner(corner0);
            return true;
        }
        char corner3 = getCells()[2][0].getContent();
        char corner4 = getCells()[0][2].getContent();
        if ((corner3 == corner1 && corner3 == corner4) && (corner1 != '\u0000' && corner3 != '\u0000' && corner4 != '\u0000')) {
            setWinner(corner3);
            return true;
        }
        return false;
    }

    public void resetBoard() {
        setActive(false);
        setComplete(false);
        resetWinner();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Cell cell = getCells()[row][col];
                cell.resetContent();
                cell.setButtonColour(Cell.getOriginalButtonColour());
                cell.setSelected(false);
            }
        }
    }


    @Override
    public String toString() {
        return super.toString();
    }

    public Cell[][] getCells() {
        return cells;
    }
    public Color getBoardGapColour() {
        return boardGapColour;
    }
    public Position getPosition() {
        return position;
    }
    public void setPosition(int row, int column) {
        this.position = new Position(row, column);
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
    public boolean isComplete() {
        return complete;
    }
    public void setComplete(boolean complete) {
        this.complete = complete;
    }
    public char getWinner() {
        return winner;
    }
    public void setWinner(char winner) {
        setActive(false);
        setComplete(true);
        this.winner = winner;
    }
    public void resetWinner() {
        this.winner = '\u0000';
    }
}
