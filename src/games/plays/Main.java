package games.plays;

import java.util.Scanner;
import java.util.Random;

import games.genericgames.Game;
import games.genericgames.Nim;
import games.genericgames.TicTacToe;

import games.players.Player;
import games.players.Human;
import games.players.RandomPlayer;

public class Main {

    public static Player choosePlayer(Scanner scanner, Random randint) {

        System.out.println("1 - joueur humain");
        System.out.println("2 - joueur aleatoire");
        int choice = scanner.nextInt();

        while (choice != 1 && choice != 2) {
            System.out.println("choix invalide, reessayez :");
            choice = scanner.nextInt();
        }

        if (choice == 1) {
            System.out.print("nom du joueur : ");
            String name = scanner.next();

            return new Human(name, scanner);
        } else {
            return new RandomPlayer(randint);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random randint = new Random();
        System.out.println("choisissez le joueur 1 :");
        Player player1 = choosePlayer(scanner, randint);
        System.out.println("choisissez le joueur 2 :");
        Player player2 = choosePlayer(scanner, randint);
        System.out.println("choisissez le jeu :");
        System.out.println("1 - nim");
        System.out.println("2 - ticTacToe");
        int choice = scanner.nextInt();

        while (choice != 1 && choice != 2) {
            System.out.println("choix invalide, reessayez :");
            choice = scanner.nextInt();
        }

        Game game;

        if (choice == 1) {

            System.out.print("nombre initial d'allumettes : ");
            int n = scanner.nextInt();

            System.out.print("nombre maximal a retirer : ");
            int k = scanner.nextInt();

            while (n <= 0 || k <= 0 || k >= n) {
                System.out.println("parametres invalide !");
                System.out.print("n : ");
                n = scanner.nextInt();
                System.out.print("k : ");
                k = scanner.nextInt();
            }

            game = new Nim(n, k, player1, player2);

        } else {
            game = new TicTacToe(player1, player2);
        }

        Orchestrator orchestrator = new Orchestrator(game);
        orchestrator.play();

        scanner.close();
    }
}