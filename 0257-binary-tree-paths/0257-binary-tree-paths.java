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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String>res= new ArrayList<>();
        AllPaths(root,res,"");
        return res;
    }

    public void AllPaths(TreeNode root,List<String>ls,String str){
        if(root==null)return;
        if(root.left==null && root.right==null){
            ls.add(str+root.val);
            return;
        }

        str=str+root.val;
        str=str+"->";
        if(root.left!=null)AllPaths(root.left,ls,str);
        if(root.right!=null)AllPaths(root.right,ls,str);

    }
}