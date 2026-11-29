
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

    public int countComponents(int n, int[][] edges) {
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
        int components = 0;

        for (int i = 0; i < n; i++) {
            // An unvisited node starts a new component
            if (!vis[i]) {
                components++;
                dfs(graph, vis, i);
            }
        }
        return components;
    }

    // Visits every node reachable from curr
    static void dfs(ArrayList<Edge>[] graph, boolean[] vis, int curr) {
        vis[curr] = true;

        for (Edge e : graph[curr]) {
            if (!vis[e.dest]) {
                dfs(graph, vis, e.dest);
            }
        }
    }
}