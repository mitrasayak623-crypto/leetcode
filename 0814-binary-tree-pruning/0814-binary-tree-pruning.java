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
    boolean containsOne(TreeNode root){
        if(root == null) return false;
        
        boolean left = containsOne(root.left);
        boolean right = containsOne(root.right);

        return left || right || root.val == 1;
    }
    public TreeNode pruneTree(TreeNode root) {
        if(root == null) return null;

        if(!containsOne(root)){
            return null;
        }

        root.left = pruneTree(root.left);
        root.right = pruneTree(root.right);

        return root;
    }
}