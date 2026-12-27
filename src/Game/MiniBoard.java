
package Game;

import javax.swing.*;
import java.awt.*;

public class MiniBoard {

    private final JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
    private final JButton[][] buttons = new JButton[3][3];
    private final Font buttonFont = new Font("Arial", Font.BOLD, 48);

    private int[] position = new int[2];

    public MiniBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                JButton btn = new JButton("");
                btn.setFont(buttonFont);
                btn.setFocusPainted(false);
                btn.setBackground(new Color(200, 200, 200));

                final int r = row;
                final int c = col;
                btn.addActionListener(e -> {
                    System.out.println("Board " + getPosition()[0] + ":" + getPosition()[1] + " Clicked square at row " + r + ", col " + c);
                });

                buttons[row][col] = btn;
                boardPanel.add(btn);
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

    public JButton[][] getButtons() {
        return buttons;
    }

    public Font getButtonFont() {
        return buttonFont;
    }

    public int[] getPosition() {
        return position;
    }
    public void setPosition(int row, int column) {
        this.position[0] = row;
        this.position[1] = column;
    }
}
