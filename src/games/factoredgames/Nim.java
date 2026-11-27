package games.factoredgames;

public class Nim {
    private int n; //nb allumette
    private int k; //nb max pr enleve allumette
    private String j1; // joueur1
    private String j2; // joueur2

    private int NCurrent; //nb courant allumette
    private String JCurrent; //nom du joueur courant


    public Nim(int n, int k, String j1, String j2) {
        this.n = n;
        this.k = k;
        this.j1= j1;
        this.j2 = j2;

        this.NCurrent = n;
        this.JCurrent = j1;
    }


    public int getInitialNbMatches() {
        return this.n;
    }

    public int getCurrentNbMatches() {
        return this.NCurrent;
    }

    public String getCurrentPlayer() {
        return this.JCurrent;
    }


    public String situationToString() {
        return "Il reste " + getCurrentNbMatches() + " allumettes";
    }


    public void removeMatches(int r) {
        this.NCurrent = this.NCurrent-r;
        if (JCurrent.equals(this.j1)) {
            JCurrent = (this.j2);
        }
        else {
            JCurrent = this.j1;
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
            return this.JCurrent;
        }
        else {
            return null;
        }
    }

}