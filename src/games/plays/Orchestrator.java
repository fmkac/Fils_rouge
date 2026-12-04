package games.plays ; 
import games.genericgames.Game;
import games.players.Player;

public class Orchestrator {
    private Game game ; 

    public Orchestrator(Game game){
        this.game = game ; 
    }

    public void play(){
        while(! this.game.isOver()){
            System.out.println(this.game.situationToString());
            Player curPlayer = this.game.getCurrentPlayer() ;
            int move = curPlayer.chooseMove(game);
            game.execute(move);
        }
        System.out.println(game.situationToString());
        Player winner = this.game.getWinner();

        if (winner == null) {
            System.out.println("match nul !");
        } else {
            System.out.println("le gagnant est : " + winner);
        }
    }
}