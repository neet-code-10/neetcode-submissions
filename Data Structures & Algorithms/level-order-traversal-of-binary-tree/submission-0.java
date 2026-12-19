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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        if(root != null) 
            q.add(root);

        List<List<Integer>> output = new ArrayList<>();

        while(!q.isEmpty()){
            List<Integer> levelVals = new ArrayList<>();
            int qLength = q.size();
            for(int i = 0; i< qLength; i++){
                TreeNode n = q.remove();
                levelVals.add(n.val);
                if(n.left !=null) q.add(n.left);
                if(n.right !=null) q.add(n.right);
            }
            output.add(levelVals);
        }

        return output;
    }
}
