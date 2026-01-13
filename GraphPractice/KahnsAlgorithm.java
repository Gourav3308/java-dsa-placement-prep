import java.util.*;

class KahnsAlgorithm {

    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    public static void creation(ArrayList<Edge>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // DAG
        graph[1].add(new Edge(1, 0));
        graph[0].add(new Edge(0, 2));
        graph[2].add(new Edge(2, 3));
    }

    public static void kahnTopoSort(ArrayList<Edge>[] graph) {

        int V = graph.length;
        int indeg[] = new int[V];

        //  Calculate indegree
        for (int i = 0; i < V; i++) {
            for (Edge e : graph[i]) {
                indeg[e.dest]++;
            }
        }

        //  Add all 0-indegree vertices
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (indeg[i] == 0) {
                q.add(i);
            }
        }

        //  BFS
        int count = 0;
        while (!q.isEmpty()) {
            int curr = q.poll();
            System.out.print(curr + " ");
            count++;

            for (Edge e : graph[curr]) {
                indeg[e.dest]--;
                if (indeg[e.dest] == 0) {
                    q.add(e.dest);
                }
            }
        }

      
        if (count < V) {
            System.out.println("\nCycle detected! Topological sort not possible.");
        }
    }

    public static void main(String[] args) {

        int v = 4;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];

        creation(graph);
        kahnTopoSort(graph);
    }
}
