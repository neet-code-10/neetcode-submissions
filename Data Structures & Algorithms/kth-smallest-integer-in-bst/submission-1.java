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
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        int counter = 0;
        TreeNode cur = root;

        while(cur != null || !stack.isEmpty()){
            while(cur!=null){ // Goind down left branch
                stack.push(cur);
                cur = cur.left;
            }

            cur = stack.pop();
            counter++;
            if(counter >=k){
                return cur.val;
            }

            cur = cur.right;
        }
        return -1;
    }
}
