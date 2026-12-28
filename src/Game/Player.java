package Game;

import Game.Utils.Position;

public class Player {

    private static char CURRENT_PLAYER;
    private static Position CURRENT_BOARD;
    private static final MacroBoard GAME_BOARD = new MacroBoard();

    public static void setStartingPlayer(char player) {
        if (player != 'O' && player != 'X') {
            return;
        }
        setCurrentPlayer(player);
    }

    public static void nextPlayer() {
        if (getCurrentPlayer() == 'X') {
            setCurrentPlayer('O');
        } else {
            setCurrentPlayer('X');
        }
    }

    public static char getCurrentPlayer() {
        return CURRENT_PLAYER;
    }
    public static void setCurrentPlayer(char currentPlayer) {
        CURRENT_PLAYER = currentPlayer;
    }
    public static Position getCurrentBoard() {
        return CURRENT_BOARD;
    }
    public static void setCurrentBoard(int r, int c) {
        CURRENT_BOARD = new Position(r, c);
        getGameBoard().findMiniBoard(CURRENT_BOARD).setActive(true);
        getGameBoard().findMiniBoard(CURRENT_BOARD).selectBoard();
    }
    public static void setCurrentBoard(Position pos) {
        CURRENT_BOARD = pos;
        getGameBoard().findMiniBoard(CURRENT_BOARD).setActive(true);
        getGameBoard().findMiniBoard(CURRENT_BOARD).selectBoard();
    }
    public static MacroBoard getGameBoard() {
        return GAME_BOARD;
    }
}
