package Game;

import javax.swing.*;
import java.awt.*;

public class Board {
    public final JPanel wrapperPanel = new JPanel(new GridLayout()) {
        @Override
        public void doLayout() {
            int padding = 20;
            int availableWidth = getWidth() - padding * 2;
            int availableHeight = getHeight() - padding * 2;

            int side = Math.max(Math.min(availableWidth, availableHeight), 100);

            int x = (getWidth() - side) / 2;
            int y = (getHeight() - side) / 2;

            getBoardPanel().setBounds(x, y, side, side);
        }
    };
    public final JPanel boardPanel = new JPanel(new GridLayout(3, 3, 0, 0));

    private final int borderThickness = 10;
    private final Color borderColour = new Color(200, 0, 200);


    public void drawBoarder(JButton element, int row, int column) {
        element.setBorder(BorderFactory.createMatteBorder(topAndLeft(row), topAndLeft(column), bottomAndRight(row), bottomAndRight(column), borderColour));
    }

    private int topAndLeft(int index) {
        if (index == 0) {
            return 0;
        } else {
            return getBorderThickness();
        }
    }

    private int bottomAndRight(int index) {
        if (index == 2) {
            return 0;
        } else {
            return getBorderThickness();
        }
    }

    public JPanel getWrapperPanel() {
        return wrapperPanel;
    }
    public JPanel getBoardPanel() {
        return boardPanel;
    }

    public int getBorderThickness() {
        return borderThickness;
    }
    public Color getBorderColour() {
        return borderColour;
    }
}
