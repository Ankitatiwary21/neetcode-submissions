class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.sq, a.sq)
        );

        for (int[] p : points) {
            int x = p[0], y = p[1];
            int dist = x * x + y * y;

            maxHeap.offer(new Pair(dist, p));

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] ans = new int[k][2];

        int i = 0;
        while (!maxHeap.isEmpty()) {
            ans[i++] = maxHeap.poll().pt;
        }

        return ans;
    }
}

class Pair {
    int sq;
    int[] pt;

    Pair(int sq, int[] pt) {
        this.sq = sq;
        this.pt = pt;
    }
}
