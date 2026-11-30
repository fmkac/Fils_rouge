package games.players ;

import java.util.Scanner;

import games.genericgames.Game;

public class Human implements Player{
    private String name ; 
    private Scanner scanner;

    public Human(String name, Scanner scanner) {
        this.name = name;
        this.scanner = scanner;
    }

    @Override
    public int chooseMove(Game game) {

        System.out.println("coups possibles :");

        for (int move : game.validMoves()) {
            System.out.println(move + " : " + game.moveToString(move));
        }

        System.out.println("choisissez un coup :");
        int move = scanner.nextInt();

        while (!game.isValid(move)) {
            System.out.println("coup invalide, reessayez :");
            move = scanner.nextInt();
        }

        return move;
    }

    @Override
    public String toString() {
        return this.name;
    }
}