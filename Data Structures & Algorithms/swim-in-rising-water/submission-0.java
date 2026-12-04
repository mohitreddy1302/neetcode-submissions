
class Solution {
    static class Pair implements Comparable<Pair> {
        int r;
        int c;
        int cost;   // the highest elevation on the path to (r, c)

        Pair(int r, int c, int cost) {
            this.r = r;
            this.c = c;
            this.cost = cost;
        }

        public int compareTo(Pair other) {
            return Integer.compare(this.cost, other.cost);
        }
    }

    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        // dist[r][c] = lowest "highest elevation" found so far to reach (r, c)
        int[][] dist = new int[n][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        dist[0][0] = grid[0][0];
        pq.add(new Pair(0, 0, grid[0][0]));

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();

            // Skip stale entries: a cheaper way to this cell was already found
            if (curr.cost > dist[curr.r][curr.c]) continue;

            // Reached the bottom-right: this is the smallest possible answer
            if (curr.r == n - 1 && curr.c == n - 1) {
                return curr.cost;
            }

            for (int[] d : dirs) {
                int nr = curr.r + d[0];
                int nc = curr.c + d[1];

                if (nr < 0 || nc < 0 || nr >= n || nc >= n) continue;

                // Going through the neighbour costs the higher of the two elevations
                int newCost = Math.max(curr.cost, grid[nr][nc]);

                if (newCost < dist[nr][nc]) {
                    dist[nr][nc] = newCost;
                    pq.add(new Pair(nr, nc, newCost));
                }
            }
        }
        return -1;   // never reached for a valid grid
    }
}