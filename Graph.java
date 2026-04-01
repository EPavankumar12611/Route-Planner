import java.util.*;

class Graph {
    int V;
    ArrayList<ArrayList<Pair>> adj;

    Graph(int V) {
        this.V = V;
        adj = new ArrayList<>();
        
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    void addEdge(int u, int v, int w) {
        adj.get(u).add(new Pair(v, w));
        adj.get(v).add(new Pair(u, w)); 
    }
}