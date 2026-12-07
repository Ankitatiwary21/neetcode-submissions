
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // Build adjacency list
        Map<Integer, List<int[]>> adj = new HashMap<>();

        for (int[] vec : times) {

            int u = vec[0];
            int v = vec[1];
            int w = vec[2];

            adj.computeIfAbsent(u, x -> new ArrayList<>()).add(new int[]{v, w});
        }

        // Min heap: {distance, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int[] result = new int[n + 1];
        Arrays.fill(result, Integer.MAX_VALUE);

        result[k] = 0;
        pq.offer(new int[]{0, k});

        // Dijkstra's Algorithm
        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int d = curr[0];
            int node = curr[1];

            // Visit adjacent nodes
            if (d > result[node]) {
                continue;
            }

            if (adj.containsKey(node)) {

                for (int[] vec : adj.get(node)) {

                    int adjNode = vec[0];
                    int dist = vec[1];

                    if (d + dist < result[adjNode]) {

                        result[adjNode] = d + dist;
                        pq.offer(new int[]{d + dist, adjNode});

                    }
                }
            }
        }

        int ans = Integer.MIN_VALUE;

        for (int i = 1; i <= n; i++) {
            ans = Math.max(ans, result[i]);
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
