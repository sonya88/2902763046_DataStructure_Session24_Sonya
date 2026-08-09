import java.util.*;

public class Graph {
    private int V; // Jumlah simpul (vertices)
    private LinkedList<Integer>[] adj; // Adjacency List

    // Konstruktor
    @SuppressWarnings("unchecked")
    public Graph(int v) {
        V = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; ++i) {
            adj[i] = new LinkedList<>();
        }
    }

    // Menambahkan sisi (edge) ke dalam graf
    public void addEdge(int v, int w) {
        adj[v].add(w);
        adj[w].add(v);
    }

    // --- 1. Breadth-First Search (BFS) ---
    public void BFS(int startNode) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        visited[startNode] = true;
        queue.add(startNode);

        System.out.print("Hasil BFS Traversal (Mulai dari simpul " + startNode + "): ");

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");

            for (int neighbor : adj[node]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // --- 2. Depth-First Search (DFS) ---
    private void DFSUtil(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : adj[node]) {
            if (!visited[neighbor]) {
                DFSUtil(neighbor, visited);
            }
        }
    }

    public void DFS(int startNode) {
        boolean[] visited = new boolean[V];
        System.out.print("Hasil DFS Traversal (Mulai dari simpul " + startNode + "): ");
        DFSUtil(startNode, visited);
        System.out.println();
    }
}

// Gunakan nama selain 'Main' dan TANPA kata 'public'
class GraphDemo {
    public static void main(String[] args) {
        Graph g = new Graph(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 4);

        System.out.println("=== Berlatih Graph Traversal di Java ===");
        
        g.BFS(0);
        g.DFS(0);
    }
}