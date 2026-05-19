import java.util.*;

/**
 * Graph represented as an adjacency list.
 * Supports directed edges, BFS, and DFS traversals.
 */
public class Graph {

    // Maps each vertex id to the vertex object
    private Map<Integer, Vertex> vertices;

    // Adjacency list: vertex id -> list of neighboring vertex ids
    private Map<Integer, List<Integer>> adjacencyList;

    public Graph() {
        vertices = new HashMap<>();
        adjacencyList = new HashMap<>();
    }

    /**
     * Adds a vertex to the graph.
     */
    public void addVertex(Vertex v) {
        vertices.put(v.getId(), v);
        // Initialize an empty neighbor list if not already present
        adjacencyList.putIfAbsent(v.getId(), new ArrayList<>());
    }

    /**
     * Adds a directed edge from vertex 'from' to vertex 'to'.
     */
    public void addEdge(int from, int to) {
        if (!vertices.containsKey(from) || !vertices.containsKey(to)) {
            throw new IllegalArgumentException(
                "Both vertices must exist in the graph. from=" + from + ", to=" + to);
        }
        adjacencyList.get(from).add(to);
    }

    /**
     * Prints the adjacency list representation of the graph.
     */
    public void printGraph() {
        System.out.println("Graph (Adjacency List):");
        // Sort by vertex id for consistent output
        List<Integer> sortedIds = new ArrayList<>(vertices.keySet());
        Collections.sort(sortedIds);
        for (int id : sortedIds) {
            System.out.print("  " + vertices.get(id) + " -> ");
            System.out.println(adjacencyList.get(id));
        }
    }

    /**
     * Breadth-First Search starting from vertex with given id.
     * Visits all reachable vertices level by level.
     * Time complexity: O(V + E)
     */
    public void bfs(int start) {
        if (!vertices.containsKey(start)) {
            System.out.println("BFS: start vertex " + start + " not found.");
            return;
        }

        Set<Integer> visited = new LinkedHashSet<>(); // preserves visit order
        Queue<Integer> queue = new LinkedList<>();

        // Enqueue the start vertex and mark it visited
        queue.add(start);
        visited.add(start);

        System.out.print("BFS from " + start + ": ");

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            // Enqueue all unvisited neighbors
            for (int neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    /**
     * Depth-First Search starting from vertex with given id.
     * Explores as deep as possible before backtracking.
     * Time complexity: O(V + E)
     */
    public void dfs(int start) {
        if (!vertices.containsKey(start)) {
            System.out.println("DFS: start vertex " + start + " not found.");
            return;
        }

        Set<Integer> visited = new LinkedHashSet<>();
        System.out.print("DFS from " + start + ": ");
        dfsHelper(start, visited);
        System.out.println();
    }

    /**
     * Recursive helper for DFS.
     */
    private void dfsHelper(int current, Set<Integer> visited) {
        visited.add(current);
        System.out.print(current + " ");

        // Recurse into each unvisited neighbor
        for (int neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited);
            }
        }
    }

    /** Returns the set of all vertex ids (used by Experiment). */
    public Set<Integer> getVertexIds() {
        return vertices.keySet();
    }
}
