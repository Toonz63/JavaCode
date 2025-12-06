// Phoenix Toon
import java.util.Queue;
import java.util.LinkedList;
public class AdjMatrixGraph {
    // Default number of vertices if no size is given
    public static final int DEF_VERT_COUNT = 10;
    // 2D square matrix where adjMatrix[i][j] is the weight of edge i -> j
    // A value of 0.0 means "no edge" between those vertices.
    private double[][] adjMatrix;
    //Default constructor.
    //Builds a graph with DEF_VERT_COUNT vertices.
    public AdjMatrixGraph() {
        this(DEF_VERT_COUNT);
    }
    // Parameterized constructor.
    // If the given size is invalid (<= 0), falls back to DEF_VERT_COUNT.
    public AdjMatrixGraph(int size) {
        if (size <= 0) {
            size = DEF_VERT_COUNT; // avoid creating an array with bad size
        }
        // Java automatically initializes all values to 0.0 (no edges yet)
        adjMatrix = new double[size][size];
    }
    //Adds or updates a directed edge from one vertex to another.
    //If indices are invalid, the method safely does nothing.
    public void addEdge(int from, int to, double weight) {
        if (!isValidIndex(from) || !isValidIndex(to)) {
            // Invalid indices: ignore to avoid runtime errors
            return;
        }
        adjMatrix[from][to] = weight;
    }
    //Helper method to check if a vertex index is inside the matrix bounds.
    private boolean isValidIndex(int v) {
        return v >= 0 && v < adjMatrix.length;
    }
    //Prints the adjacency matrix line by line.
    //Each row represents a "from" vertex and each column a "to" vertex.
    public void printAdjMatrix() {
        for (int i = 0; i < adjMatrix.length; i++) {
            for (int j = 0; j < adjMatrix[i].length; j++) {
                System.out.print(adjMatrix[i][j]);
                if (j < adjMatrix[i].length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    //Runs a depth-first search starting from vertex 0 and prints each visited vertex index on its own line.
    public void printDFS() {
        printDFSFrom(0);
    }
    //Runs a depth-first search starting from the given vertex
    //and prints all reachable vertices in visitation order.
    //Ties are broken by visiting lower-index neighbors first.
    public void printDFSFrom(int start) {
        if (!isValidIndex(start)) {
            return; // invalid starting vertex, nothing to do
        }

        boolean[] visited = new boolean[adjMatrix.length];
        dfsHelper(start, visited);
    }

    
    //Recursive DFS helper method.
    private void dfsHelper(int v, boolean[] visited) {
        visited[v] = true;
        System.out.println(v); // print in visitation order
        // Check all possible neighbors in ascending index order
        for (int i = 0; i < adjMatrix.length; i++) {
            // Non-zero entry means there is an edge v -> i
            if (adjMatrix[v][i] != 0 && !visited[i]) {
                dfsHelper(i, visited);
            }
        }
    }
    //Runs a breadth-first search starting from vertex 0
    //and prints each visited vertex index on its own line.
    public void printBFS() {
        printBFSFrom(0);
    }
    //Runs a breadth-first search starting from the given vertex
    //and prints all reachable vertices in visitation order.
    //Ties are broken by visiting lower-index neighbors first.oid printBFSFrom(int start) {
    public void printBFSFrom(int start) {    
    	if (!isValidIndex(start)) {
            return;
        }
        boolean[] visited = new boolean[adjMatrix.length];
        Queue<Integer> queue = new LinkedList<>();
        // Start at the given vertex
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int v = queue.remove();
            System.out.println(v);
            // Check all neighbors in ascending index order
            for (int i = 0; i < adjMatrix.length; i++) {
                if (adjMatrix[v][i] != 0 && !visited[i]) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
    }
}