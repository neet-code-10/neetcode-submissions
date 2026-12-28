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
        if(node == null)
            return null;
        Map<Node, Node> copyMap = new HashMap<>();

        cloneNode(node, copyMap);
        return copyMap.get(node);
    }

    void cloneNode(Node n, Map<Node, Node> map){
        Node n2 = map.getOrDefault(n, new Node(n.val));
        map.putIfAbsent(n, n2);

        for(Node nb:n.neighbors){
            if(!map.containsKey(nb)){
                cloneNode(nb, map);
            }
            map.get(n).neighbors.add(map.get(nb));
        }
    }
}