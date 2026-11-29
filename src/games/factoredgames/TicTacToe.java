package games.factoredgames;

public class TicTacToe extends AbstractGame{
    private String[][] tab ; 


    public TicTacToe(String player1, String player2){
        super(player1, player2) ; 
        this.tab = new String[3][3] ; 
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                this.tab[r][c] = ".";
            }
        }
    }

    @Override 
    public void doExecute(int move){
        int col = move% 3 ;
        int row = (move-col)/3 ;
        tab[row][col] = super.getCurrentPlayer();
    }

    public boolean isValid(int move){
        int col = move% 3 ;
        int row = (move-col)/3 ;
        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            return ".".equals(this.tab[row][col]);
        }
        return false ;
    }

    public boolean wins(String player, int row, int col , int deltaRow , int deltaCol){
        int r1 = row;
        int c1 = col;
        int r2 = row + deltaRow;
        int c2 = col + deltaCol;
        int r3 = row + 2 * deltaRow;
        int c3 = col + 2 * deltaCol;

        if (r3 < 0 || r3 >= 3 || c3 < 0 || c3 >= 3) {
            return false;
        }
        return player.equals(tab[r1][c1]) && player.equals(tab[r2][c2]) && player.equals(tab[r3][c3]);
    }

    public String getWinner() {
        String[] players = {super.player1, super.player2};
        for (String j : players) {
            for (int r = 0; r < 3; r++) {
                if (wins(j, r, 0, 0, 1)) {
                    return j;
                }
            }
            for (int c = 0; c < 3; c++) {
                if (wins(j, 0, c, 1, 0)) {
                    return j;
                }
            }
            if (wins(j, 0, 0, 1, 1)) {
                return j;
            }
            if (wins(j, 2, 0, -1, 1)) {
                return j;
            }
        }

        return null;
    }

    public boolean isOver() {
        // Si un joueur a gagné, la partie est terminée
        if (getWinner() != null) {
            return true;
        }
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (".".equals(tab[r][c])) {
                    return false; // Il reste des cases à jouer
                }
            }
        }
        return true;
    }
    public String situationToString() {
        String res = "";
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                res += this.tab[r][c];
                if (c < 2) {
                    res += " ";
                }
            }
            res += System.lineSeparator();
        }
        return res;
    }
    
}