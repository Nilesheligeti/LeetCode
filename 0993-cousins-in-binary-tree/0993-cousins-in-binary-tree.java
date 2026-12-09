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
    public boolean isCousins(TreeNode root, int x, int y) {
        int level[]={-1,-1};
        int parent[]={-1,-1};
        Cousins(root,x,y,level,parent,0,new TreeNode(-1));
        if(level[0]==level[1] && parent[0]!=parent[1])return true;
        return false;
    }

    public void Cousins(TreeNode root,int x,int y,int []level,int []parent,int currlevel,TreeNode par){
        if(root==null)return;
        if(root.val==x){
            level[0]=currlevel;
            parent[0]=par.val;
        }
        if(root.val==y){
            level[1]=currlevel;
            parent[1]=par.val;
        }

        Cousins(root.left,x,y,level,parent,currlevel+1,root);
        Cousins(root.right,x,y,level,parent,currlevel+1,root);
    }
}