import java.util.*;

class Dijkstra {

    static void shortestPath(Graph g, int src) {
        int V = g.V;

        int[] dist = new int[V];
        int[] parent = new int[V]; 

        Arrays.fill(dist, Integer.MAX_VALUE);

    
        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        dist[src] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.weight - b.weight);
        pq.add(new Pair(src, 0));

        while (!pq.isEmpty()) {
            Pair curr = pq.poll();

            for (Pair neighbor : g.adj.get(curr.node)) {
                if (curr.weight + neighbor.weight < dist[neighbor.node]) {

                    dist[neighbor.node] = curr.weight + neighbor.weight;

                    parent[neighbor.node] = curr.node; 

                    pq.add(new Pair(neighbor.node, dist[neighbor.node]));
                }
            }
        }

        for (int i = 0; i < V; i++) {
            System.out.print("Path to " + i + ": ");
            printPath(i, parent);
            System.out.println(" | Distance = " + dist[i]);
        }
    }


    static void printPath(int node, int[] parent) {
        if (parent[node] == node) {
            System.out.print(node);
            return;
        }

        printPath(parent[node], parent);
        System.out.print(" -> " + node);
    }
}