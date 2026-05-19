/**
 * Entry point. Demonstrates the graph system on small, medium, and large graphs.
 */
public class Main {

    public static void main(String[] args) {

        // ----------------------------------------------------------------
        // 1. Small graph (10 vertices) – print structure + traversal order
        // ----------------------------------------------------------------
        System.out.println("===== SMALL GRAPH (10 vertices) =====");
        Graph small = new Graph();
        for (int i = 0; i < 10; i++) small.addVertex(new Vertex(i));

        // Add some directed edges
        int[][] smallEdges = {
            {0,1},{0,2},{1,3},{1,4},{2,5},{2,6},{3,7},{4,8},{5,9},{6,9},{7,8},{8,9}
        };
        for (int[] e : smallEdges) small.addEdge(e[0], e[1]);

        small.printGraph();
        System.out.println();

        long t0 = System.nanoTime();
        small.bfs(0);
        long t1 = System.nanoTime();
        System.out.println("  BFS time: " + (t1 - t0) + " ns");

        long t2 = System.nanoTime();
        small.dfs(0);
        long t3 = System.nanoTime();
        System.out.println("  DFS time: " + (t3 - t2) + " ns");

        // ----------------------------------------------------------------
        // 2. Medium and large graphs – performance experiment
        // ----------------------------------------------------------------
        System.out.println("\n===== PERFORMANCE EXPERIMENT =====");
        Experiment exp = new Experiment();
        exp.runMultipleTests();
        exp.printResults();
    }
}
