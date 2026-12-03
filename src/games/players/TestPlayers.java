package games.players;

import gamestests.players.HumanTests;
import gamestests.players.RandomPlayerTests;

public class TestPlayers {

    public static void main(String[] args) {

        boolean ok = true;

        HumanTests humanTester = new HumanTests();
        ok = humanTester.testChooseMove(false) && ok;

        RandomPlayerTests randomTester = new RandomPlayerTests();
        ok = randomTester.testChooseMove() && ok;

        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}