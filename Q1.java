import java.util.*;

class Graph {
    private Map<String, Map<String, Integer>> capacity = new HashMap<>();
    private Set<String> nodes = new HashSet<>();

    public void addEdge(String u, String v, int cap) {
        capacity.putIfAbsent(u, new HashMap<>());
        capacity.putIfAbsent(v, new HashMap<>());

        capacity.get(u).put(v, cap);
        capacity.get(v).putIfAbsent(u, 0);

        nodes.add(u);
        nodes.add(v);
    }

    public boolean bfs(String source, String sink, Map<String, String> parent) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        queue.add(source);
        visited.add(source);

        while (!queue.isEmpty()) {
            String u = queue.poll();

            for (String v : capacity.get(u).keySet()) {
                if (!visited.contains(v) && capacity.get(u).get(v) > 0) {
                    visited.add(v);
                    parent.put(v, u);

                    if (v.equals(sink))
                        return true;

                    queue.add(v);
                }
            }
        }
        return false;
    }

    public int edmondsKarp(String source, String sink) {
        int maxFlow = 0;
        Map<String, String> parent = new HashMap<>();

        while (bfs(source, sink, parent)) {
            int pathFlow = Integer.MAX_VALUE;
            String s = sink;

            while (!s.equals(source)) {
                String u = parent.get(s);
                pathFlow = Math.min(pathFlow, capacity.get(u).get(s));
                s = u;
            }

            s = sink;
            while (!s.equals(source)) {
                String u = parent.get(s);

                capacity.get(u).put(s,
                        capacity.get(u).get(s) - pathFlow);

                capacity.get(s).put(u,
                        capacity.get(s).get(u) + pathFlow);

                s = u;
            }

            maxFlow += pathFlow;
            parent.clear();
        }

        return maxFlow;
    }
}

public class Q1 {
    public static void main(String[] args) {

        Graph g = new Graph();

        g.addEdge("A", "D", 3);
        g.addEdge("C", "A", 3);
        g.addEdge("A", "B", 3);
        g.addEdge("C", "D", 1);
        g.addEdge("B", "C", 4);
        g.addEdge("E", "C", 2);
        g.addEdge("D", "E", 2);
        g.addEdge("D", "F", 6);
        g.addEdge("E", "B", 1);
        g.addEdge("F", "G", 9);
        g.addEdge("E", "G", 1);

        int maxFlow = g.edmondsKarp("A", "G");

        System.out.println("Maximum Flow from A to G = " + maxFlow);
    }
}