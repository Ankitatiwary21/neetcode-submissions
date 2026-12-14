class Solution {

    Map<String, PriorityQueue<String>> graph = new HashMap<>();
    List<String> result = new ArrayList<>();

    public List<String> findItinerary(List<List<String>> tickets) {

        // Build the graph
        for (List<String> ticket : tickets) {

            String from = ticket.get(0);
            String to = ticket.get(1);

            graph.putIfAbsent(from, new PriorityQueue<>());

            graph.get(from).offer(to);
        }

        // Start DFS from JFK
        dfs("JFK");

        // Reverse the result
        Collections.reverse(result);

        return result;
    }

    private void dfs(String airport) {

        PriorityQueue<String> neighbors = graph.get(airport);

        while (neighbors != null && !neighbors.isEmpty()) {

            String nextAirport = neighbors.poll();

            dfs(nextAirport);
        }

        result.add(airport);
    }
}