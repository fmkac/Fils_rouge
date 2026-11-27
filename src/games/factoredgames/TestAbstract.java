package games.factoredgames ; 
import gamestests.factoredgames.AbstractGameTests;
import gamestests.factoredgames.NimTests;
import gamestests.factoredgames.TicTacToeTests;


public class TestAbstract {
    public static void main(String[] args) {
        boolean ok = true;
        AbstractGameTests abstractGameTester = new AbstractGameTests();
        ok = ok && abstractGameTester.testGetCurrentPlayer();
        ok = ok && abstractGameTester.testExecute();

        NimTests nimTester = new NimTests();
        ok = ok && nimTester.testExtends();
        ok = ok && nimTester.testGetCurrentPlayer();
        ok = ok && nimTester.testExecute();
        ok = ok && nimTester.testIsValid();
        ok = ok && nimTester.testIsOver();
        ok = ok && nimTester.testGetWinner();

        /*TicTacToeTests ticTacToeTester = new TicTacToeTests();
        ok = ok && ticTacToeTester.testExtends();
        ok = ok && ticTacToeTester.testGetCurrentPlayer();
        ok = ok && ticTacToeTester.testExecuteAndIsValid();
        ok = ok && ticTacToeTester.testWins(); // si wins() est implementee
        ok = ok && ticTacToeTester.testGetWinner();
        ok = ok && ticTacToeTester.testIsOver();*/

        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}

/*
compilation : javac -d ../build -cp :../lib/gamestests.jar games/factoredgames/*.java
executtation : java -cp ../build:../lib/gamestests.jar games.factoredgames.TestAbstract
*/