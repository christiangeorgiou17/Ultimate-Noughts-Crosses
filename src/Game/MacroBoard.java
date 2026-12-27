package Game;

import javax.swing.*;
import java.awt.*;

public class MacroBoard {

    private final JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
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

    @Override
    public String toString() {
        return super.toString();
    }

    public JPanel getBoardPanel() {
        return boardPanel;
    }

    public MiniBoard[][] getBoards() {
        return boards;
    }
}
