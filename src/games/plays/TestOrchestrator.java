package games.plays;

import gamestests.plays.OrchestratorTests;

public class TestOrchestrator {

    public static void main(String[] args) {

        boolean ok = true;

        OrchestratorTests tester = new OrchestratorTests();
        ok = tester.testPlay(false) && ok;

        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}