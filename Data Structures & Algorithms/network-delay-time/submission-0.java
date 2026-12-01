
class Solution {
    static class Edge {
        int src;
        int dest;
        int wt;

        Edge(int s, int d, int w) {
            src = s;
            dest = d;
            wt = w;
        }
    }

    static class Pair implements Comparable<Pair> {
        int n;
        int dist;

        Pair(int n, int dist) {
            this.n = n;
            this.dist = dist;
        }

        // Pairs with a smaller distance come first in the priority queue
        public int compareTo(Pair other) {
            return Integer.compare(this.dist, other.dist);
        }
    }

    public int networkDelayTime(int[][] times, int n, int k) {
        // Nodes are labelled 1..n, so the arrays have size n + 1
        ArrayList<Edge>[] graph = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] t : times) {
            graph[t[0]].add(new Edge(t[0], t[1], t[2]));
        }

        // dist[x] = shortest time found so far to reach x from k
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // Always process the node with the smallest distance next
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(k, 0));

        boolean[] vis = new boolean[n + 1];

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();

            // Skip stale entries: this node was already finalised
            if (vis[curr.n]) continue;
            vis[curr.n] = true;

            for (Edge e : graph[curr.n]) {
                // Relax: a shorter way to e.dest through curr.n?
                if (dist[curr.n] + e.wt < dist[e.dest]) {
                    dist[e.dest] = dist[curr.n] + e.wt;
                    pq.add(new Pair(e.dest, dist[e.dest]));
                }
            }
        }

        // The signal reaches everyone when the farthest node gets it
        int answer = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;   // some node never receives the signal
            }
            answer = Math.max(answer, dist[i]);
        }
        return answer;
    }
}