
package Game;

import Game.Utils.Position;

import javax.swing.*;
import java.awt.*;

public class MiniBoard extends Board {

    private final Cell[][] cells = new Cell[3][3];
    private final Color boardGapColour = new Color(200, 0, 200);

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
        this.winner = winner;
    }
}
