
import Game.MacroBoard;
import Game.Player;
import Game.Utils.Position;

import javax.swing.*;
import java.awt.*;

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

            frame.setSize(windowSize);
            frame.setLocationRelativeTo(null);

            frame.setVisible(true);
        });
    }
}
