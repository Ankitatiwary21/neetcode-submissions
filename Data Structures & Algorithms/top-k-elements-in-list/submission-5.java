class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for (int element : nums) {
            freqMap.put(element, freqMap.getOrDefault(element, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(freqMap.get(a), freqMap.get(b))
        );

        for (int element : freqMap.keySet()) {
            pq.offer(element);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        int[] res = new int[k];
        int index = 0;

        while (!pq.isEmpty()) {
            res[index++] = pq.poll();
        }

        return res;
    }
}