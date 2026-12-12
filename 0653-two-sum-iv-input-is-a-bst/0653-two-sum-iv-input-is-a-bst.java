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
    public boolean findTarget(TreeNode root, int k) {
        List<Integer>ls=new ArrayList<>();
        Inorder(root,ls);
        

        int low=0;
        int high=ls.size()-1;
        while(low<high){
            int sum=ls.get(low)+ls.get(high);
            if(sum==k)return true;
            else if(sum<k){
                low++;
            }
            else high--;
        }
        return false;

    }

    void Inorder(TreeNode root,List<Integer>ls){
        if(root==null)return;
        Inorder(root.left,ls);
        ls.add(root.val);
        Inorder(root.right,ls);
    }
}