package Game;

public class Player {
    private static char CURRENT_PLAYER;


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
}
