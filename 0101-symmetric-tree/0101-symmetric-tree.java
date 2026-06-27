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
    public boolean isSymmetric(TreeNode root) {
        return root==null||Sym(root.left,root.right);
    }


    public boolean Sym(TreeNode left,TreeNode right){
        if(left==null || right==null)return left==right;
        if(left.val!=right.val)return false;
        return Sym(left.left,right.right) && Sym(left.right,right.left);
    }
}