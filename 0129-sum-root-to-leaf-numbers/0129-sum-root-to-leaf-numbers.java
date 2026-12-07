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
    int sum=0;
    public int sumNumbers(TreeNode root) {
        Sum(root,0);
        return sum;
    }

    public void Sum(TreeNode root,int num){
        if(root==null){   
            return;
        }

        num=num*10+root.val;
        if(root.left==null && root.right==null){
            sum+=num;
            return;
        }

        Sum(root.left,num);
        Sum(root.right,num);
    }
}