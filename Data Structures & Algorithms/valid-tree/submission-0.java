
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

    public boolean validTree(int n, int[][] edges) {
        // A tree on n nodes has exactly n - 1 edges
        if (edges.length != n - 1) {
            return false;
        }

        // Build the undirected graph: add an edge in both directions
        ArrayList<Edge>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            graph[e[0]].add(new Edge(e[0], e[1], 0));
            graph[e[1]].add(new Edge(e[1], e[0], 0));
        }

        boolean[] vis = new boolean[n];

        // A cycle means it is not a tree
        if (hasCycle(graph, 0, -1, vis)) {
            return false;
        }

        // Every node must be reachable from node 0
        for (boolean v : vis) {
            if (!v) return false;
        }
        return true;
    }

    static boolean hasCycle(ArrayList<Edge>[] graph, int curr, int parent, boolean[] vis) {
        vis[curr] = true;

        for (Edge e : graph[curr]) {
            // Skip the edge we just came from
            if (e.dest == parent) continue;

            // Reached a visited node by another path: cycle
            if (vis[e.dest]) return true;

            if (hasCycle(graph, e.dest, curr, vis)) return true;
        }
        return false;
    }
}