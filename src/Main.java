
import Game.MacroBoard;
import Game.Player;

import javax.swing.*;

public class Main {
    public static void main() {

        Player.setStartingPlayer('X');

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Ultimate Noughts & Crosses");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            MacroBoard mainBoard = new MacroBoard();
            mainBoard.getWrapperPanel().add(mainBoard.getBoardPanel());
            frame.add(mainBoard.getWrapperPanel());

            frame.setSize(750, 750);
            frame.setLocationRelativeTo(null);

            frame.setVisible(true);
        });
    }
}
