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
    List<Integer>ans=new ArrayList<>();
    public List<Integer> rightSideView(TreeNode root) {
        int level=0;
        ans.clear();
        RightView(root,level);
        return ans;
    }

    void RightView(TreeNode root,int level){
        if(root==null)return;
        if(level==ans.size()){
            ans.add(root.val);
        }
        RightView(root.right,level+1);
        RightView(root.left,level+1);
    }
}