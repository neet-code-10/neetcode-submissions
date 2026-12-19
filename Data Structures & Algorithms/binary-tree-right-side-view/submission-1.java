/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        List<Integer> output = new LinkedList<>();

        if(root != null){
            q.add(root);
        }

        while(!q.isEmpty()){ // Start a level
            int qlen = q.size();
            for(int i = 0; i < qlen; i++){
                TreeNode n = q.remove();
                if(n.left != null){
                    q.add(n.left);
                }
                if(n.right != null){
                    q.add(n.right);
                }
                // If last one
                if(i == qlen-1){
                    output.add(n.val);
                }
            }
        }
        return output;
    }
}
