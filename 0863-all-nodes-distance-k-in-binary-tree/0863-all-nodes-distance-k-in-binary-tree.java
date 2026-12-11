/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Set<TreeNode>res=new HashSet<>();
        Map<TreeNode,TreeNode>mp=new HashMap<>();
        ArrayList<Integer>ans=new ArrayList<>();
        Populate(root,null,mp);
        Distance(target,res,mp,k,ans);
        return ans;
    }

    void Populate(TreeNode root,TreeNode par,Map<TreeNode,TreeNode>mp){
        if(root==null)return;
        mp.put(root,par);
        Populate(root.left,root,mp);
        Populate(root.right,root,mp);
        return;
    }

    void Distance(TreeNode currNode,Set<TreeNode>set,Map<TreeNode,TreeNode>mp,int k,ArrayList<Integer>ls){
        if(currNode==null || set.contains(currNode) || k<0)return ;
        set.add(currNode);
        if(k==0){
            ls.add(currNode.val);
        }

        Distance(currNode.left,set,mp,k-1,ls);
        Distance(currNode.right,set,mp,k-1,ls);
        Distance(mp.get(currNode),set,mp,k-1,ls);
        return;
    }
}