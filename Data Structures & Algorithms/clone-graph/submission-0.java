/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {

        HashMap<Node, Node> oldToNew = new HashMap<>();

        return dfs(node, oldToNew);
    }

    private Node dfs(Node node, HashMap<Node, Node> oldToNew) {

        if (node == null) {
            return null;
        }

        // If already cloned, return the existing clone
        if (oldToNew.containsKey(node)) {
            return oldToNew.get(node);
        }

        // Create a copy of the current node
        Node copy = new Node(node.val);

        // Store mapping before visiting neighbours
        oldToNew.put(node, copy);

        // Clone all neighbours
        for (Node nei : node.neighbors) {
            copy.neighbors.add(dfs(nei, oldToNew));
        }

        return copy;
    }
}
