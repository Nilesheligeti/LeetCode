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
    public int sumOfLeftLeaves(TreeNode root) {
        return SumofLeftLeaves(root,false);  
    }

    public int SumofLeftLeaves(TreeNode root,boolean flag){
        if(root==null)return 0;
        if(root.left==null && root.right==null && flag){
            return root.val;
            
        }

        int ls=SumofLeftLeaves(root.left,true);
        int rs=SumofLeftLeaves(root.right,false);
        return ls+rs;
    }
}