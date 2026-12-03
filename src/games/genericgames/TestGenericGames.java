package games.genericgames;

import gamestests.genericgames.AbstractGameTests;
import gamestests.genericgames.NimTests;
import gamestests.genericgames.TicTacToeTests;

public class TestGenericGames {

    public static void main(String[] args) {

        boolean ok = true;

        // Tests AbstractGame
        AbstractGameTests abstractGameTester = new AbstractGameTests();

        ok = abstractGameTester.testGetCurrentPlayer() && ok;
        ok = abstractGameTester.testExecute() && ok;

        // Tests Nim
        NimTests nimTester = new NimTests();

        ok = nimTester.testGetInitialNbMatches() && ok;
        ok = nimTester.testGetCurrentNbMatches() && ok;
        ok = nimTester.testGetCurrentPlayer() && ok;
        ok = nimTester.testExecute() && ok;
        ok = nimTester.testIsValid() && ok;
        ok = nimTester.testValidMoves() && ok;
        ok = nimTester.testIsOver() && ok;
        ok = nimTester.testGetWinner() && ok;
        ok = nimTester.testCopy() && ok;

        // Tests TicTacToe
        TicTacToeTests ticTacToeTester = new TicTacToeTests();

        ok = ticTacToeTester.testGetCurrentPlayer() && ok;
        ok = ticTacToeTester.testExecuteAndIsValid() && ok;
        ok = ticTacToeTester.testValidMoves() && ok;
        ok = ticTacToeTester.testWins() && ok;
        ok = ticTacToeTester.testGetWinner() && ok;
        ok = ticTacToeTester.testIsOver() && ok;
        ok = ticTacToeTester.testCopy() && ok;

        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}