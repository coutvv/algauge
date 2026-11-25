package com.lomovtsev.competition;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Abridged Problem Description:
 * Let (x, y) be the integer coordinates of a student’s house on a 2D plane. There
 * are 2N students and we want to pair them into N groups. Let di be the distance
 * between the houses of 2 students in group i. Form N groups such that cost= PN
 * i=1 di
 * is minimized. Output the minimum cost as a floating point number with 2 digits
 * precision in one line. Constraints: 1 < N < 8 and 0 < x, y < 1000.
 * Sample input (with explanation):
 * N = 2; Coordinates of the 2N = 4 houses are {1, 1}, {8, 6}, {6, 8}, and {1, 3}.
 * Sample output (with explanation):
 * cost = 4.83.
 */
public class AmbridgeProblemRecursiveBacktracking {

    final int m; // 2N
    final double[][] distances;
    private final List<Point> points;
    
    final boolean[] used;


    public AmbridgeProblemRecursiveBacktracking(List<Point> points) {
        m = points.size();
        distances = initDistances(points);
        this.points = points;
        used = new boolean[m];
    }

    double best = Double.MAX_VALUE;
    List<Pair> pairs = new ArrayList<>();
    List<Pair> bestPairs = new ArrayList<>();
    
    public double solve() {
        return solve(0.0);
    }

    public double solve(double cur) {
        if (cur >= best) {
            return cur;
        }
        // find first match
        int i = 0;
        while (i < m && used[i]) {
            i++;
        }
        if (i == m) {
            best = cur;
            bestPairs.clear();
            bestPairs.addAll(pairs);
            return cur;
        }

        used[i] = true;
        for (int j = i + 1; j < m; j++) { // find next pairs
            if (!used[j]) {
                used[j] = true;
                Pair pair = new Pair(points.get(i), points.get(j));
                pairs.add(pair);
                double nextCur = cur + distances[j][i];
                solve(nextCur);
                used[j] = false;
                pairs.removeLast();
            }
        }
        used[i] = false;
        return best;
    }

    private double[][] initDistances(List<Point> points) {
        var size = points.size();
        var result = new double[size][size];
        for (int i = 0; i < size; i++) {
            var point = points.get(i);
            for (int j = i + 1; j < size; j++) {
                var next = points.get(j);
                var dist = next.distance(point);
                result[i][j] = dist;
                result[j][i] = dist;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        var example = List.of(
                new Point(1, 1), 
                new Point(8, 6), 
                new Point(6, 8),
                new Point(1, 3)
        );
        
        AmbridgeProblemRecursiveBacktracking problem = new AmbridgeProblemRecursiveBacktracking(example);
        
        var result = problem.solve(0.0);
        System.out.println(result);
        System.out.println(problem.bestPairs);
    }

    public record Point(int x, int y) {
        public double distance(Point p2) {
            return Math.hypot(x - p2.x, y - p2.y);
        }

        @NotNull
        @Override
        public String toString() {
            return String.format("(%d, %d)", x, y);
        }
    }
    
    record Pair(Point i, Point j) {
        @NotNull
        @Override
        public String toString() {
            return String.format("{%s - %s}", i, j);
        }
    }
}
