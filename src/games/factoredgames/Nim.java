package games.factoredgames;

public class Nim extends AbstractGame {
    private int NbMatches; //nb allumette i
    private int maxNbMatches; //nb max pr enleve allumette
    private int currentNbMatches; //nb courant allumette


    public Nim(int NbMatches, int maxNbMatches, String player1, String player2) {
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

    public String situationToString() {
        return "Il reste " + getCurrentNbMatches() + " allumettes";
    }

    public boolean isValid(int r) {
        if (r>0 && r<=this.currentNbMatches && r<= this.maxNbMatches) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean isOver() {
        if (this.currentNbMatches == 0) {
            return true;
        }
        else {
            return false;
        }
    }

    public String getWinner() {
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

}