package Game;

import Game.Utils.Position;

public class Player {

    private static char CURRENT_PLAYER;
    private static Position CURRENT_BOARD_POSITION;
    private static final MacroBoard GAME_BOARD = new MacroBoard();

    private static char winner;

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

    public static void endGame(char winner) {
        System.out.println("Game Won");
        setWinner(winner);
        getGameBoard().deactivateAllMiniBoards();
    }


    public static char getCurrentPlayer() {
        return CURRENT_PLAYER;
    }
    public static void setCurrentPlayer(char currentPlayer) {
        CURRENT_PLAYER = currentPlayer;
    }
    public static Position getCurrentBoard() {
        return CURRENT_BOARD_POSITION;
    }
    public static void setCurrentBoardPosition(int r, int c) {
        CURRENT_BOARD_POSITION = new Position(r, c);
        getGameBoard().findMiniBoard(CURRENT_BOARD_POSITION).setActive(true);
        getGameBoard().findMiniBoard(CURRENT_BOARD_POSITION).selectBoard();
    }
    public static void setCurrentBoardPosition(Position pos) {
        CURRENT_BOARD_POSITION = pos;
        getGameBoard().findMiniBoard(CURRENT_BOARD_POSITION).setActive(true);
        getGameBoard().findMiniBoard(CURRENT_BOARD_POSITION).selectBoard();
    }
    public static MacroBoard getGameBoard() {
        return GAME_BOARD;
    }
    public static char getWinner() {
        return winner;
    }
    public static void setWinner(char winner) {
        Player.winner = winner;
    }
}
