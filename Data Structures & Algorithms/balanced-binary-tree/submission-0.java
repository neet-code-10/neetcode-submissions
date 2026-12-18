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
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true;
        if(!isBalanced(root.left) || !isBalanced(root.right)) return false;
        int lh = getHeight(root.left);
        int rh = getHeight(root.right);
        return Math.abs(lh-rh) <= 1;
    }
    private int getHeight(TreeNode root){
        if(root == null) return 0;
        int height = Math.max(
            getHeight(root.left),
            getHeight(root.right) ) +1;
        return height;
    }
}
