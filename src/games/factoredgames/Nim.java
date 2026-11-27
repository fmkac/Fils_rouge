package games.factoredgames;

public class Nim {
    private int n; //nb allumette
    private int k; //nb max pr enleve allumette
    private String player1; // joueur1
    private String player2; // joueur2

    private int NCurrent; //nb courant allumette
    private String currentPlayer; //nom du joueur courant


    public Nim(int n, int k, String player1, String player2) {
        this.n = n;
        this.k = k;
        this.player1= player1;
        this.player2 = player2;

        this.NCurrent = n;
        this.currentPlayer = player1;
    }


    public int getInitialNbMatches() {
        return this.n;
    }

    public int getCurrentNbMatches() {
        return this.NCurrent;
    }

    public String getCurrentPlayer() {
        return this.currentPlayer;
    }


    public String situationToString() {
        return "Il reste " + getCurrentNbMatches() + " allumettes";
    }


    public void removeMatches(int r) {
        this.NCurrent = this.NCurrent-r;
        if (currentPlayer.equals(this.player1)) {
            currentPlayer = (this.player2);
        }
        else {
            currentPlayer = this.player1;
        }
    }

    public boolean isValid(int r) {
        if (r>0 && r<=this.NCurrent && r<= this.k) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean isOver() {
        if (this.NCurrent == 0) {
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

}