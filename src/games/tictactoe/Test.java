package games.tictactoe;
import gamestests.tictactoe.TicTacToeTests;

public class Test {
    public static void main(String[] args) {
        boolean ok = true;
        TicTacToeTests ticTacToeTester=new TicTacToeTests();
        ok = ok && ticTacToeTester.testGetCurrentPlayer();
        ok = ok && ticTacToeTester.testExecuteAndIsValid();
        ok = ok && ticTacToeTester.testGetWinner();
        ok = ok && ticTacToeTester.testIsOver();
        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}

/*
compilation : javac -d ../build -cp :../lib/gamestests.jar games/TicTacToe/*.java
executtation : java -cp ../build:../lib/gamestests.jar games.nim.Test
*/