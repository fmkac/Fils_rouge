package games.genericgames;

import java.util.ArrayList;
import java.util.List;
import games.players.Player;

public class TicTacToe extends AbstractGame{
    private Player[][] tab ; 


    public TicTacToe(Player player1, Player player2){
        super(player1, player2) ;
        this.tab = new Player[3][3] ; 
        
    }

    @Override
    public String moveToString(int move) {
        int row = move / 3;
        int col = move % 3;

        return "(" + row + ", " + col + ")";
    }

    @Override 
    public  TicTacToe  copy() {
        TicTacToe cop = new TicTacToe(this.player1, this.player2) ;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                cop.tab[r][c] = this.tab[r][c];
            }
        }
        cop.currentPlayer = this.currentPlayer;
        return cop ;
    }
    @Override
    public List<Integer> validMoves() {
        List<Integer> moves = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            if (isValid(i)) {
                moves.add(i);
            }
        }

        return moves;
    }

    @Override 
    protected void doExecute(int move){
        int col = move% 3 ;
        int row = (move-col)/3 ;
        tab[row][col] = super.getCurrentPlayer();
    }

    public boolean isValid(int move){
        int col = move% 3 ;
        int row = (move-col)/3 ;
        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            return tab[row][col] == null;
        }
        return false ;
    }

    public boolean wins(Player player, int row, int col , int deltaRow , int deltaCol){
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

    public Player getWinner() {
        Player[] players = {super.player1, super.player2};
        for (Player j : players) {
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
                if (tab[r][c] == null ) {
                    return false; // Il reste des cases à jouer
                }
            }
        }
        return true;
    }

    @Override
    public String situationToString() {
        String res = "";

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {

                if (tab[r][c] == null) {
                    res += ".";
                } else if (tab[r][c].equals(player1)) {
                    res += "X";
                } else {
                    res += "O";
                }
                if (c < 2) {
                    res += " ";
                }
            }
            res += System.lineSeparator();
        }

        return res;
    }
    
    
}