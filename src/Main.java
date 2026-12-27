
import Game.MacroBoard;

import javax.swing.*;

public class Main {
    public static void main() {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Ultimate Noughts & Crosses");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            MacroBoard mainBoard = new MacroBoard();
            frame.add(mainBoard.getBoardPanel());

            frame.setSize(400, 300);
            frame.setLocationRelativeTo(null);

            frame.setVisible(true);
        });
    }
}
