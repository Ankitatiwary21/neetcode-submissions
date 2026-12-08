
class Solution {

    int[] parent;
    int[] rank;

    // Find with Path Compression
    public int find(int x) {

        if (x == parent[x]) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }

    // Union by Rank
    public void Union(int x, int y) {

        int x_parent = find(x);
        int y_parent = find(y);

        if (x_parent == y_parent) {
            return;
        }

        if (rank[x_parent] > rank[y_parent]) {

            parent[y_parent] = x_parent;

        } else if (rank[x_parent] < rank[y_parent]) {

            parent[x_parent] = y_parent;

        } else {

            parent[x_parent] = y_parent;
            rank[y_parent]++;
        }
    }

    // Kruskal's Algorithm
    public int Kruskal(ArrayList<int[]> vec) {

        int sum = 0;

        for (int[] temp : vec) {

            int u = temp[0];
            int v = temp[1];
            int wt = temp[2];

            int parent_u = find(u);
            int parent_v = find(v);

            if (parent_u != parent_v) {

                Union(u, v);
                sum += wt;
            }
        }

        return sum;
    }

    public int minCostConnectPoints(int[][] points) {

        int V = points.length;

        parent = new int[V];
        rank = new int[V];

        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        ArrayList<int[]> vec = new ArrayList<>();

        // Generate all possible edges
        for (int i = 0; i < V; i++) {

            for (int j = i + 1; j < V; j++) {

                int x1 = points[i][0];
                int y1 = points[i][1];

                int x2 = points[j][0];
                int y2 = points[j][1];

                int d = Math.abs(x1 - x2) + Math.abs(y1 - y2);

                vec.add(new int[]{i, j, d});
            }
        }

        // Sort edges by weight
        Collections.sort(vec, (v1, v2) -> Integer.compare(v1[2], v2[2]));

        return Kruskal(vec);
    }
}
