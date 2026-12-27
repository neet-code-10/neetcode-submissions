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
        if(node == null) return null;

        Map<Integer, Node> nodemap = new TreeMap<>();
        cloneNode(node, nodemap);
        return nodemap.get(1);

    }

    private void cloneNode(Node n, Map<Integer, Node> map){
        Node nprime = new Node(n.val);
        map.putIfAbsent(n.val, nprime);

        for(Node n2:n.neighbors){
            if(!map.keySet().contains(n2.val)){
                cloneNode(n2, map);
            }
            nprime.neighbors.add(map.get(n2.val));
        }
    }
}