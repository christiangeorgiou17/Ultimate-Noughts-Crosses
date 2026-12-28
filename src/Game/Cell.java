package Game;

import javax.swing.*;
import java.awt.*;

public class Cell {
    private JButton button;
    private final Font buttonFont = new Font("Arial", Font.BOLD, 48);
    private final Color buttonColour = new Color(230, 230, 230);
    private final int[] position = new int[2];

    private boolean selected = false;
    private char content;

    public Cell() {
        this.button = new JButton("");
        this.button.setFont(getButtonFont());
        this.button.setFocusPainted(false);
        this.button.setBackground(getButtonColour());
    }

    public void buttonPressedAction() {
        if (isSelected()) {
            return;
        }
        setSelected(true);
        setContent(Player.getCurrentPlayer());
        Player.nextPlayer();
    }

    public JButton getButton() {
        return button;
    }
    public void setButton(JButton button) {
        this.button = button;
    }
    public int[] getPosition() {
        return position;
    }
    public Font getButtonFont() {
        return buttonFont;
    }
    public Color getButtonColour() {
        return buttonColour;
    }
    public boolean isSelected() {
        return selected;
    }
    public void setSelected(boolean selected) {
        this.selected = selected;
    }
    public char getContent() {
        return content;
    }
    public void setContent(char content) {
        this.content = content;
        this.button.setText(Character.toString(getContent()));
    }
}
