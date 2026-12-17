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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null){
            return null;
        }
        if(root.val > key){
            root.left = deleteNode(root.left, key);
        } else if(root.val < key){
            root.right = deleteNode(root.right, key);
        } else { // found node to remove
            if(root.left == null && root.right == null){ 
                // no child, just delete
                return null;
            } else if (root.left == null ^ root.right == null){
                // one child, return that child as replacement
                return root.left != null? root.left:root.right;
            } else {
                TreeNode nextVal = findReplacementNode(root.right);
                root.val = nextVal.val;
                root.right = deleteNode(root.right, root.val);
            }
        }
        return root;
    }

    private TreeNode findReplacementNode(TreeNode root){
        if(root.left == null){
            return root;
        } else {
            return findReplacementNode(root.left);
        }
    }
}