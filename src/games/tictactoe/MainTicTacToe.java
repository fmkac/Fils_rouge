package games.tictactoe;

import java.util.Scanner;

public class MainTicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TicTacToe game = new TicTacToe("X", "O");

        while (!game.isOver()) {
            System.out.println(game.situationToString());
            String joueur = game.getCurrentPlayer();
            System.out.println("c'est au joueur " + joueur + " de jouer : ");


            System.out.print("Ligne (0 à 2) : ");
            while (!scanner.hasNextInt()) {
                System.out.println("il y a une erreur dans votre saissis. ressayez :");
                scanner.next(); 
            }
            int r = scanner.nextInt();
            

            System.out.print("Colonne (0 à 2) : ");
            while (!scanner.hasNextInt()) {
                System.out.println("il y a une erreur dans votre saissis. ressayez :");
                scanner.next(); 
            }
            int c = scanner.nextInt();

         

            if (game.isValid(r, c)) {
                game.execute(r, c);
            } else {
                System.out.println("Coup invalide, réessayez !");
            }
        }

        System.out.println(game.situationToString());
        String winner = game.getWinner();
        if (winner != null) {
            System.out.println("le joueur " + winner + " a gagne !");
        } else {
            System.out.println("match nul !");
        }
        scanner.close();
    }
}