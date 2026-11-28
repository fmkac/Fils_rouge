package games.genericgames;

import java.util.ArrayList;
import java.util.List;
import games.players.Player;

public class Nim extends AbstractGame {
    private int NbMatches; //nb allumette i
    private int maxNbMatches; //nb max pr enleve allumette
    private int currentNbMatches; //nb courant allumette


    public Nim(int NbMatches, int maxNbMatches, Player player1, Player player2) {
        super(player1,player2);
        
        this.NbMatches = NbMatches;
        this.maxNbMatches = maxNbMatches;

        this.currentNbMatches = NbMatches;
    }


    public int getInitialNbMatches() {
        return this.NbMatches;
    }

    public int getCurrentNbMatches() {
        return this.currentNbMatches;
    }

    @Override
    public String situationToString() {
        return "Il reste " + getCurrentNbMatches() + " allumettes";
    }

    @Override
    public boolean isValid(int r) {
        if (r>0 && r<=this.currentNbMatches && r<= this.maxNbMatches) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public boolean isOver() {
        if (this.currentNbMatches == 0) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public Player getWinner() {
        if (isOver()) {
            return this.currentPlayer;
        }
        else {
            return null;
        }
    }

    @Override
    protected void doExecute(int n) {
        this.currentNbMatches -= n;
    }

     @Override
    public List<Integer> validMoves() {
        List<Integer> moves = new ArrayList<>();

        for (int i = 1; i <= this.maxNbMatches
                && i <= this.currentNbMatches; i++) {
            moves.add(i);
        }

        return moves;
    }

    @Override
    public String moveToString(int move) {
        if (move == 1) {
            return "Retirer 1 allumette";
        }
        return "Retirer " + move + " allumettes";
    }

    @Override
    public Nim copy() {
        Nim res = new Nim(
            this.NbMatches,
            this.maxNbMatches,
            this.player1,
            this.player2
        );
        res.currentNbMatches = this.currentNbMatches;
        res.currentPlayer = super.currentPlayer;
        return res;
    }

}