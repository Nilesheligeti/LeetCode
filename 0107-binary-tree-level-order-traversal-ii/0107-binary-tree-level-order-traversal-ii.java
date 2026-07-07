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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>>ans=new ArrayList<>();
        if(root==null)return ans;
        
        Queue<TreeNode>q=new LinkedList<>();
        q.add(root);
        boolean flag=true;
        while(q.size()>0){
            int s=q.size();
            
            List<Integer>list=new ArrayList<>();
            for(int i=0;i<s;i++){
                TreeNode f=q.poll();
                //int ind=(!flag)?i:(s-i-1);
                list.add(f.val);
                if(f.left!=null)q.add(f.left);
                if(f.right!=null)q.add(f.right);
            }
            //flag=!flag;
            ans.add(list);
        }
        Collections.reverse(ans);
        return ans;
    
    }
    
   // public void levelorder(TreeNode root,List<List<Integer>>ans){
        
}