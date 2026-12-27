package Game;

import javax.swing.*;
import java.awt.*;

public class Board {
    public final JPanel boardPanel = new JPanel(new GridLayout(3, 3, 0, 0));

    private final int borderThickness = 10;
    private final Color borderColour = new Color(255, 0, 0);

    public JPanel getBoardPanel() {
        return boardPanel;
    }

    public void drawBoarder(JButton element, int row, int column) {
        element.setBorder(BorderFactory.createMatteBorder(topAndLeft(row), topAndLeft(column), bottomAndRight(row), bottomAndRight(column), borderColour));
    }
    public void drawBoarder(JPanel element, int row, int column) {
        element.setBorder(BorderFactory.createMatteBorder(topAndLeft(row), topAndLeft(column), bottomAndRight(row), bottomAndRight(column), borderColour));
    }
    public void drawBoarder(JPanel element, int row, int column, Color colour) {
        element.setBorder(BorderFactory.createMatteBorder(topAndLeft(row), topAndLeft(column), bottomAndRight(row), bottomAndRight(column), colour));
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

    public int getBorderThickness() {
        return borderThickness;
    }
    public Color getBorderColour() {
        return borderColour;
    }
}
