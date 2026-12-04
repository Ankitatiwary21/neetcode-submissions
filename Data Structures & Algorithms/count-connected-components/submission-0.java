
class Solution {

    public int find(int node, int[] par) {
        while (node != par[node]) {
            par[node] = par[par[node]];
            node = par[node];
        }
        return node;
    }

    public int union(int n1, int n2, int[] par, int[] size) {

        int p1 = find(n1, par);
        int p2 = find(n2, par);

        if (p1 == p2) {
            return 0;
        }
        if (size[p2] > size[p1]) {
            par[p1] = p2;
            size[p2] += size[p1];
        } 
        else {
            par[p2] = p1;
            size[p1] += size[p2];
        }

        return 1;
    }

    public int countComponents(int n, int[][] edges) {

        int[] par = new int[n];
        int[] size = new int[n];

        // Initially, every node is its own parent
        for (int i = 0; i < n; i++) {
            par[i] = i;
            size[i] = 1;
        }

        int res = n;

        for (int[] edge : edges) {
            int n1 = edge[0];
            int n2 = edge[1];

            res -= union(n1, n2, par, size);
        }

        return res;
    }
}
