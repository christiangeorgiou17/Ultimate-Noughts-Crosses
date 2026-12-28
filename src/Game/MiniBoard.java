
package Game;

import javax.swing.*;
import java.awt.*;

public class MiniBoard extends Board {

    private final Cell[][] cells = new Cell[3][3];
    private final Color boardGapColour = new Color(200, 0, 200);

    private final int[] position = new int[2];

    private boolean active;
    private boolean complete = false;
    private char winner;

    public MiniBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Cell cell = new Cell();
                drawBoarder(cell.getButton(), row, col);

                final int r = row;
                final int c = col;
                cell.getButton().addActionListener(e -> {
                    cell.buttonPressedAction();
//                    System.out.println("Board " + getPosition()[0] + ":" + getPosition()[1] + " Clicked square at row " + r + ", col " + c);
                });

                cells[row][col] = cell;
                boardPanel.add(cell.getButton());
            }
        }
        boardPanel.setBorder(BorderFactory.createLineBorder(getBoardGapColour(), getBorderThickness()));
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
    public int[] getPosition() {
        return position;
    }
    public void setPosition(int row, int column) {
        this.position[0] = row;
        this.position[1] = column;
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
