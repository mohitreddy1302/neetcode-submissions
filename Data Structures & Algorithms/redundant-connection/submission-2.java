

class Solution {
    static int par[];   // par[x] = parent of x (a root points to itself)
    static int rank[];  // rank[x] = rough height of x's tree

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;   // nodes are labelled 1..n, so there are n edges and n nodes
        init(n + 1);            // +1 so index n exists

        for (int[] e : edges) {
            // If both ends are already in the same group, this edge closes a cycle
            if (!union(e[0], e[1])) {
                return e;
            }
        }
        return new int[0];      // never reached for valid input
    }

    // Every node starts as its own group
    public static void init(int n) {
        par = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            par[i] = i;
        }
    }

    // Returns the root of x, and compresses the path on the way back
    public static int find(int x) {
        if (x == par[x]) {
            return x;
        }
        return par[x] = find(par[x]);
    }

    // Merges the groups of a and b. Returns false if they were already together.
    public static boolean union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if (parA == parB) {
            return false;
        }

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
/*Complexity: O(n · α(n)) time, which is effectively O(n), since there are n edges and each union is nearly constant. O(n) space for par and rank.*/