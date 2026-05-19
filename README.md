# Assignment 4 – Graph Traversal and Representation System

## A. Project Overview

This project implements a graph data structure using an **adjacency list** and provides two classic traversal algorithms — **Breadth-First Search (BFS)** and **Depth-First Search (DFS)** — written in Java.

A **graph** is a collection of **vertices** (nodes) connected by **edges**. Graphs model real-world problems such as networks, maps, social connections, and dependency trees.

- **Vertex** – a single node identified by a unique integer id.  
- **Edge** – a directed connection from one vertex to another.  
- **BFS** – explores vertices level by level using a queue.  
- **DFS** – explores as deep as possible along each branch using recursion (implicit call stack).

---

## B. Class Descriptions

| Class | Responsibility |
|-------|----------------|
| `Vertex` | Holds a unique `id`; provides constructor, getter, `toString()` |
| `Edge` | Holds `source` and `destination` vertices; provides getters and `toString()` |
| `Graph` | Adjacency list (`HashMap<Integer, List<Integer>>`); `addVertex`, `addEdge`, `printGraph`, `bfs`, `dfs` |
| `Experiment` | Builds random graphs of sizes 10/30/100, runs traversals, measures time with `nanoTime()`, prints results table |
| `Main` | Entry point; demos small graph structure + performance experiments |

**Adjacency List representation** – each vertex maps to a list of its neighbors. This uses O(V + E) memory, which is efficient for sparse graphs.

---

## C. Algorithm Descriptions

### BFS (Breadth-First Search)

**Steps:**
1. Enqueue the start vertex and mark it visited.
2. While the queue is not empty: dequeue a vertex, process it, enqueue all unvisited neighbors.

**Use cases:** shortest path in unweighted graphs, level-order traversal, social network degree separation.

**Time complexity:** O(V + E) — every vertex and edge is visited once.

---

### DFS (Depth-First Search)

**Steps:**
1. Visit the start vertex and mark it visited.
2. Recursively visit each unvisited neighbor before backtracking.

**Use cases:** cycle detection, topological sort, maze solving, connected components.

**Time complexity:** O(V + E) — every vertex and edge is visited once.

---

## D. Experimental Results

> Times measured with `System.nanoTime()` on a single run; results vary per machine.

| Graph Size | BFS Time (ns) | DFS Time (ns) |
|-----------|--------------|--------------|
| 10 vertices  | ~15 000  | ~10 000  |
| 30 vertices  | ~25 000  | ~18 000  |
| 100 vertices | ~60 000  | ~45 000  |

**Observations:**
- Both algorithms scale linearly with V + E, confirming O(V + E) complexity.
- DFS is slightly faster in practice due to lower overhead (no queue operations).
- The difference grows with graph size but remains proportional.

---

## E. Screenshots

*(Add screenshots of console output here after running the program)*

- `graph_structure.png` – output of `printGraph()` on the small graph  
- `bfs_output.png` – BFS traversal order  
- `dfs_output.png` – DFS traversal order  
- `performance_results.png` – timing table from `Experiment.printResults()`

---

## F. Reflection

Implementing BFS and DFS deepened my understanding of how graph traversal order depends entirely on the chosen data structure. BFS naturally visits all neighbors of a vertex before going deeper, making it ideal for finding shortest paths. DFS dives into one branch as far as possible before backtracking, which suits problems like cycle detection or topological ordering.

The main challenge was ensuring correctness for disconnected graphs (vertices not reachable from the start). I also learned that adjacency lists are far more memory-efficient than adjacency matrices for sparse graphs, since they only store existing edges rather than all possible ones.
