
class Solution {
    static class Edge {
        int src;
        int dest;
        int wt;

        Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    // Entry in the priority queue: a vertex v and the cost c of the edge that reached it
    static class Pair implements Comparable<Pair> {
        int v;
        int cost;

        Pair(int v, int cost) {
            this.v = v;
            this.cost = cost;
        }

        public int compareTo(Pair p2) {
            return this.cost - p2.cost;
        }
    }

    public int minCostConnectPoints(int[][] points) {
        ArrayList<Edge>[] graph = buildGraph(points);
        return prims(graph);
    }

    // Every pair of points is connected, with weight equal to their Manhattan distance
    public static ArrayList<Edge>[] buildGraph(int[][] points) {
        int n = points.length;
        ArrayList<Edge>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int d = manhattan(points[i], points[j]);
                graph[i].add(new Edge(i, j, d));
                graph[j].add(new Edge(j, i, d));
            }
        }
        return graph;
    }

    public static int manhattan(int[] a, int[] b) {
        return Math.abs(a[0] - b[0]) + Math.abs(a[1] - b[1]);
    }

    public static int prims(ArrayList<Edge>[] graph) {
        boolean[] vis = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(0, 0));   // start from vertex 0 with cost 0
        int finalCost = 0;        // total weight of the MST

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();

            // Skip vertices already in the tree
            if (!vis[curr.v]) {
                vis[curr.v] = true;
                finalCost += curr.cost;

                // Offer every edge leaving curr.v to vertices not yet in the tree
                for (int i = 0; i < graph[curr.v].size(); i++) {
                    Edge e = graph[curr.v].get(i);
                    if (!vis[e.dest]) {
                        pq.add(new Pair(e.dest, e.wt));
                    }
                }
            }
        }

        return finalCost;
    }
}
/*"I treat the points as a complete graph with Manhattan distances as edge weights, then run Prim's with a priority queue. There are about n² edges, and each one is pushed and popped at most once at O(log n) each, so the time is O(n² log n). The graph and queue take O(n²) space. For this dense graph, Prim's without a heap would take O(n²) time."*/