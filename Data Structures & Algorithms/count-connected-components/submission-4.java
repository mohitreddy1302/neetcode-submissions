
/*class Solution {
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
}*/
class Solution {
    static int par[];   // par[x] = parent of x (a root points to itself)
    static int rank[];  // rank[x] = rough height of x's tree, used to keep trees shallow

    public int countComponents(int n, int[][] edges) {
        init(n);

        // At the start, every node is its own component
        int components = n;

        for (int[] e : edges) {
            // Each merge joins two components into one
            if (union(e[0], e[1])) {
                components--;
            }
        }
        return components;
    }

    // Every element starts as its own group
    public static void init(int n) {
        par = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            par[i] = i;
        }
    }

    // Returns the root (group representative) of x, and compresses the path on the way back
    public static int find(int x) {
        if (x == par[x]) {
            return x;
        }
        // Point x directly at the root, so later finds are faster
        return par[x] = find(par[x]);
    }

    // Merges the groups containing a and b. Returns true if they were separate before.
    public static boolean union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if (parA == parB) {
            return false;   // already in the same group
        }

        // Attach the shorter tree under the taller one to keep trees shallow
        if (rank[parA] == rank[parB]) {
            par[parB] = parA;
            rank[parA]++;
        } else if (rank[parA] < rank[parB]) {
            par[parA] = parB;
        } else {
            par[parB] = parA;
        }
        return true;
    }
}
/*"I'll use Union-Find. I start with each node in its own group, then go through the edges. For each edge, I merge the two endpoints if they're in different groups, and each successful merge reduces the component count by one. Time is about O(n + E), since each operation is nearly constant with path compression and union by rank. Space is O(n) for the parent and rank arrays, because I don't need to store the graph. I could also do a DFS, which has the same time but uses O(n + E) space and recursion."*/