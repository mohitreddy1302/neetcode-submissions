
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // k stops means k + 1 flights, so run k + 1 rounds
        for (int i = 0; i <= k; i++) {
            // Relax from the previous round's distances only,
            // so each round uses at most one more flight
            int[] next = dist.clone();
            for (int[] f : flights) {
                int u = f[0], v = f[1], w = f[2];
                if (dist[u] == Integer.MAX_VALUE) continue;
                if (dist[u] + w < next[v]) {
                    next[v] = dist[u] + w;
                }
            }
            dist = next;
        }
/*After round i, prices[v] is the cheapest cost to reach v using at most i flights, not exactly i.*/
        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}
/*"Bellman-Ford with k + 1 rounds gives O((k + 1) · E) time and O(n) space, where E is the number of flights."*/