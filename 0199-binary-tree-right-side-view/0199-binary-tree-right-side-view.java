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
    List<Integer>list=new ArrayList<>();

    public List<Integer> rightSideView(TreeNode root) {
        int level=0;
        RightView(root,level);
        return list;
    }

    public void RightView(TreeNode root,int level){
        if(root==null)return;
        if(level==list.size()){
            list.add(root.val);
        }
        RightView(root.right,level+1);
        RightView(root.left,level+1);
    }
}