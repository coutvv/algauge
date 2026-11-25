package com.lomovtsev.competition;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class AmbridgeProblemRecursiveBacktrackingTest {

    @Test
    void solveSimple() {
        var example = List.of(
                new AmbridgeProblemRecursiveBacktracking.Point(1, 1),
                new AmbridgeProblemRecursiveBacktracking.Point(8, 6),
                new AmbridgeProblemRecursiveBacktracking.Point(6, 8),
                new AmbridgeProblemRecursiveBacktracking.Point(1, 3)
        );


        AmbridgeProblemRecursiveBacktracking problem = new AmbridgeProblemRecursiveBacktracking(example);

        var result = problem.solve();

        Assertions.assertEquals(4.83, Math.round(result * 100.0) / 100.0);
    }

    @Test
    void solveDifficult() {

        var example = List.of(
                new AmbridgeProblemRecursiveBacktracking.Point(0, 0),
                new AmbridgeProblemRecursiveBacktracking.Point(1, 0),
                new AmbridgeProblemRecursiveBacktracking.Point(2, 0),
                
                new AmbridgeProblemRecursiveBacktracking.Point(1, 1),
                new AmbridgeProblemRecursiveBacktracking.Point(2, 1),
                
                new AmbridgeProblemRecursiveBacktracking.Point(0, 2),
                new AmbridgeProblemRecursiveBacktracking.Point(1, 2),
                new AmbridgeProblemRecursiveBacktracking.Point(2, 2)
        );


        AmbridgeProblemRecursiveBacktracking problem = new AmbridgeProblemRecursiveBacktracking(example);

        var result = problem.solve();
        
        var round = Math.round(result * 100.0) / 100.0;
        System.out.println(problem.bestPairs);

        Assertions.assertEquals(4.41, round);
    }
}
