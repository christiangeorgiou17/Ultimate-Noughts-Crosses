
import Game.MacroBoard;
import Game.Player;
import Game.Utils.Position;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {

    private final static Dimension windowSize = new Dimension(750, 750);

    private static final char startingPlayer = 'X';
    private static final Position startingPosition = new Position(1, 1);

    public static void main() {

        Player.setStartingPlayer(startingPlayer);
        Player.setCurrentBoardPosition(startingPosition);

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Ultimate Noughts & Crosses");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            MacroBoard mainBoard = Player.getGameBoard();
            mainBoard.getWrapperPanel().add(mainBoard.getBoardPanel());
            frame.add(mainBoard.getWrapperPanel());


            JRootPane root = frame.getRootPane();
            root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("released R"), "resetOnce");
            root.getActionMap().put("resetOnce", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                   mainBoard.resetAll();
                }
            });


            frame.setSize(windowSize);
            frame.setLocationRelativeTo(null);

            frame.setVisible(true);
        });
    }
}
