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
    public boolean isValidBST(TreeNode root) {

        if(root.left==null && root.right==null)return true;

        List<Integer>al=new ArrayList<>();
        inorder(root,al);

        
        for(int i=1;i<al.size();i++){
            if(!(al.get(i-1)<al.get(i)))return false;
        }

        return true;

    }

    public void inorder(TreeNode root,List<Integer>al){
        if(root==null)return;
        inorder(root.left,al);
        al.add(root.val);
        inorder(root.right,al);

    }
}