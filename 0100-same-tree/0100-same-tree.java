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
    List<Integer>list1=new ArrayList<>();
    List<Integer>list2=new ArrayList<>();

    public boolean isSameTree(TreeNode p, TreeNode q) {
        T1(p);
        T2(q);

        if(list1.size()!=list2.size())return false;

        for(int i=0;i<list1.size();i++){
            if(!list1.get(i).equals(list2.get(i)))return false;
        }

        return true;
    }

    public void T1(TreeNode p){
            if(p==null){
                list1.add(100000);
                return;
            }
            list1.add(p.val);
            T1(p.left);
            T1(p.right);
        
    }

    public void T2(TreeNode q){
            if(q==null){
                list2.add(100000);
                return;
            }
            list2.add(q.val);
            T2(q.left);
            T2(q.right);
        
    }
}