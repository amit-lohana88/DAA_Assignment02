import java.util.*;

class Node implements Comparable<Node> {
    int vertex, distance;

    Node(int vertex, int distance) {
        this.vertex = vertex;
        this.distance = distance;
    }

    public int compareTo(Node other) {
        return Integer.compare(this.distance, other.distance);
    }
}

public class Q3 {

    static final int V = 9;

    static void printPath(int[] parent, int j) {
        if (parent[j] == -1) {
            System.out.print(j);
            return;
        }

        printPath(parent, parent[j]);
        System.out.print(" -> " + j);
    }

    public static void dijkstra(List<List<Node>> graph, int source) {

        int[] dist = new int[V];
        int[] parent = new int[V];
        boolean[] visited = new boolean[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[source] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {

            int u = pq.poll().vertex;

            if (visited[u])
                continue;

            visited[u] = true;

            for (Node neighbor : graph.get(u)) {

                int v = neighbor.vertex;
                int weight = neighbor.distance;

                if (!visited[v] &&
                        dist[u] + weight < dist[v]) {

                    dist[v] = dist[u] + weight;
                    parent[v] = u;

                    pq.add(new Node(v, dist[v]));
                }
            }
        }

        System.out.println(
                "=== Dijkstra's Algorithm: Shortest Paths from Source Vertex 0 ===\n");

        System.out.printf("%-8s%-10s%s\n",
                "Vertex", "Distance", "Path");

        for (int i = 0; i < V; i++) {
            System.out.printf("%-8d%-10d", i, dist[i]);
            printPath(parent, i);
            System.out.println();
        }

        System.out.println("\n=== Shortest Path Tree ===");

        int totalWeight = 0;

        for (int i = 0; i < V; i++) {
            if (parent[i] != -1) {
                int weight = dist[i] - dist[parent[i]];
                totalWeight += weight;

                System.out.println(parent[i] +
                        " -> " + i +
                        " (weight " + weight + ")");
            }
        }

        System.out.println(
                "\nTotal weight of Shortest Path Tree = "
                        + totalWeight);
    }

    public static void main(String[] args) {

        List<List<Node>> graph = new ArrayList<>();

        for (int i = 0; i < V; i++)
            graph.add(new ArrayList<>());

        int[][] edges = {
                {0,1,4},
                {0,7,8},
                {1,2,8},
                {1,7,11},
                {2,3,7},
                {2,8,2},
                {2,5,4},
                {3,4,9},
                {3,5,14},
                {4,5,10},
                {5,6,2},
                {6,7,1},
                {6,8,6},
                {7,8,7}
        };

        for (int[] e : edges) {
            graph.get(e[0]).add(
                    new Node(e[1], e[2]));
            graph.get(e[1]).add(
                    new Node(e[0], e[2]));
        }

        dijkstra(graph, 0);
    }
}