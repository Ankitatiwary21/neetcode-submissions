class Solution {
    public String foreignDictionary(String[] words) {

        int n = words.length;

        ArrayList<HashSet<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < 26; i++) {
            graph.add(new HashSet<>());
        }

        int[] indegree = new int[26];
        boolean[] present = new boolean[26];

        int totalCharacters = 0;

        // Mark all characters present in words
        for (String word : words) {
            for (char ch : word.toCharArray()) {

                int c = ch - 'a';

                if (!present[c]) {
                    present[c] = true;
                    totalCharacters++;
                }
            }
        }

        // Build graph by comparing adjacent words
        for (int i = 0; i < n - 1; i++) {

            String first = words[i];
            String second = words[i + 1];

            int len = Math.min(first.length(), second.length());

            int j = 0;

            while (j < len && first.charAt(j) == second.charAt(j)) {
                j++;
            }

            // Invalid prefix condition
            if (j == len && first.length() > second.length()) {
                return "";
            }

            // First differing character gives an ordering
            if (j < len) {

                int u = first.charAt(j) - 'a';
                int v = second.charAt(j) - 'a';

                if (!graph.get(u).contains(v)) {
                    graph.get(u).add(v);
                    indegree[v]++;
                }
            }
        }

        // Kahn's Algorithm (BFS)
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < 26; i++) {

            if (present[i] && indegree[i] == 0) {
                q.offer(i);
            }
        }

        StringBuilder result = new StringBuilder();

        while (!q.isEmpty()) {

            int node = q.poll();

            result.append((char) (node + 'a'));

            for (int neighbour : graph.get(node)) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.offer(neighbour);
                }
            }
        }

        // Check for cycle
        if (result.length() != totalCharacters) {
            return "";
        }

        return result.toString();
    }
}