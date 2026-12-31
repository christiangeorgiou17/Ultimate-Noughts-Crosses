package Game;

import Game.Utils.Position;

import javax.swing.*;
import java.awt.*;

public class Cell {

    private JButton button;
    private final Font buttonFont = new Font("Arial", Font.BOLD, 48);
    private final static Color originalButtonColour = new Color(230, 230, 230);
    private Color buttonColour = new Color(230, 230, 230);
    private final Color buttonSelectedColour = new Color(105, 200, 125);

    private final Color xFontColour = new Color(80, 0, 0);
    private final Color xBackgroundColour = new Color(160, 0, 0);
    private final Color oFontColour = new Color(0, 0, 190);
    private final Color oBackgroundColour = new Color(90, 90, 190);

    private Position position;
    private MiniBoard board;

    private boolean selected = false;
    private char content;

    public Cell(Position position, MiniBoard board) {
        this.button = new JButton("");
        this.button.setFont(getButtonFont());
        this.button.setFocusPainted(false);
        this.button.setBackground(getButtonColour());

        this.getButton().addActionListener(e -> {
            this.buttonPressedAction();
        });

        setPosition(position);
        setBoard(board);
    }

    public void buttonPressedAction() {
        if ((! getBoard().isActive()) || isSelected() || (getBoard().isComplete())) {
            return;
        }
        Player.getGameBoard().deactivateAllMiniBoards();

        setSelected(true);
        setContent(Player.getCurrentPlayer());
        switch (Player.getCurrentPlayer()) {
            case 'X':
                getButton().setForeground(getxFontColour());
                break;
            case 'O':
                getButton().setForeground(getoFontColour());
                break;
        }
        if (getBoard().checkWin()) {
            getBoard().colourWonBoard(Player.getCurrentPlayer());
        }
        Player.nextPlayer();
        Player.setCurrentBoardPosition(getPosition());
        MiniBoard boardToActivate = Player.getGameBoard().findMiniBoard(getPosition());
        boardToActivate.setActive(true);
        if (boardToActivate.checkWin() || boardToActivate.isComplete()) {
            Player.getGameBoard().activateAllMiniBoards();
        }

        if (Player.getGameBoard().checkWin()) {
            System.out.println("Game Won");
        }
    }

    public void inSelectedBoard() {
        getButton().setBackground(getButtonSelectedColour());
    }
    public void inUnselectedBoard() {
        getButton().setBackground(getButtonColour());
    }
    public void inXBoard() {
        setButtonColour(getxBackgroundColour());
    }
    public void inOBoard() {
        setButtonColour(getoBackgroundColour());
    }


    public JButton getButton() {
        return button;
    }
    public void setButton(JButton button) {
        this.button = button;
    }
    public Position getPosition() {
        return position;
    }
    public void setPosition(Position pos) {
        this.position = pos;
    }
    public void setPosition(int x, int y) {
        this.position = new Position(x, y);
    }
    public MiniBoard getBoard() {
        return board;
    }
    public void setBoard(MiniBoard board) {
        this.board = board;
    }
    public Font getButtonFont() {
        return buttonFont;
    }
    public static Color getOriginalButtonColour() {
        return originalButtonColour;
    }
    public Color getButtonColour() {
        return buttonColour;
    }
    public void setButtonColour(Color buttonColour) {
        getButton().setBackground(buttonColour);
        this.buttonColour = buttonColour;
    }
    public Color getButtonSelectedColour() {
        return buttonSelectedColour;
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
        getButton().setText(Character.toString(getContent()));
    }
    public void resetContent() {
        setContent('\u0000');
        getButton().setText("");
    }
    public Color getxFontColour() {
        return xFontColour;
    }
    public Color getxBackgroundColour() {
        return xBackgroundColour;
    }
    public Color getoFontColour() {
        return oFontColour;
    }
    public Color getoBackgroundColour() {
        return oBackgroundColour;
    }
}
