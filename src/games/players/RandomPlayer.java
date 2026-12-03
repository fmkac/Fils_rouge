package games.players; 

import java.util.Random;
import java.util.List;
import games.genericgames.Game;


public class RandomPlayer implements Player {
    private Random randint  ; 

    public  RandomPlayer( Random randint){
        this.randint = randint ; 

    }
    @Override 
    public int chooseMove(Game game){
        List<Integer> lstMoves = game.validMoves() ;
        int n  = lstMoves.size() ; 
        int move = lstMoves.get(randint.nextInt(n)) ;
        return move ; 

    }

    @Override 
    public String toString(){
        return "Joueur aléatoire n° " + this.hashCode() ;
    }
    
}