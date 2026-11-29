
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

        // Start only from node 0: a tree is one connected piece
        if (detectCycleUtil(graph, vis, 0, -1)) {
            return false;
        }

        // Every node must have been reached from node 0
        for (boolean v : vis) {
            if (!v) return false;
        }
        return true;
    }

    // curr: the node we are at
    // par: the node we came from (-1 for the start node)
    static boolean detectCycleUtil(ArrayList<Edge>[] graph, boolean[] vis, int curr, int par) {
        // Mark curr as visited on this path
        vis[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            // case 3: neighbor not visited yet, and the recursion finds a cycle below it
            if (!vis[e.dest]) {
                if (detectCycleUtil(graph, vis, e.dest, curr)) {
                    return true;
                }
            }
            // case 1: neighbor already visited and it is not the node we came from,
            // so we found an edge back into the current path: a cycle
            else if (e.dest != par) {
                return true;
            }
            // case 2: neighbor is the parent we came from, so ignore it
        }

        return false;
    }
}
/*Yes. A graph is a valid tree when it is connected and has no cycles. The code checks both:

No cycles: the DFS with the parent check returns true if it finds an edge back into the current path.
Connected: every node must be reached from node 0.*/