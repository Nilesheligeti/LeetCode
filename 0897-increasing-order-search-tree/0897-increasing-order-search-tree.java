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
    public TreeNode increasingBST(TreeNode root) {
        List<Integer>ls=new ArrayList<>();
        Inorder(root,ls);
        TreeNode dummy=new TreeNode(-1);
        TreeNode nn=dummy;

        for(int i=0;i<ls.size();i++){
            dummy.right=new TreeNode(ls.get(i));
            dummy=dummy.right;
        }

        return nn.right;
    }

    void Inorder(TreeNode root,List<Integer>ls){
        if(root==null)return;
        Inorder(root.left,ls);
        ls.add(root.val);
        Inorder(root.right,ls);
    }
}