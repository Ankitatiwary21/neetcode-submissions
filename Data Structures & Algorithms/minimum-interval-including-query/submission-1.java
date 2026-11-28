class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int n = queries.length;
        int[] result = new int[n];
        int[][] sortedQueries = new int[n][2];

        for (int i = 0; i < n; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }

        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));

        // Min heap: {interval size, interval end}
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int i = 0;

        for (int[] query : sortedQueries) {
            int q = query[0];
            int index = query[1];

            // Add all intervals whose start <= query
            while (i < intervals.length && intervals[i][0] <= q) {
                int l = intervals[i][0];
                int r = intervals[i][1];

                int size = r - l + 1;

                minHeap.offer(new int[]{size, r});
                i++;
            }

            // Remove intervals that cannot contain the query
            while (!minHeap.isEmpty() && minHeap.peek()[1] < q) {
                minHeap.poll();
            }

            // Store the minimum interval size
            result[index] = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
        }

        return result;
    }
}