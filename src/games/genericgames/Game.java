package games.genericgames;

import java.util.List;
import games.players.Player;

public interface Game {

    Player getCurrentPlayer();
    boolean isValid(int move);
    void execute(int move);
    boolean isOver();
    Player getWinner();

    List<Integer> validMoves();

    String moveToString(int move);
    String situationToString();
    Game copy();
}
