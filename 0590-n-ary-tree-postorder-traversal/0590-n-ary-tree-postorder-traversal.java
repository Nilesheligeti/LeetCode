/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
}
*/

class Solution {
    public List<Integer> postorder(Node root) {
        List<Integer>ans=new ArrayList<>();
        PostOrder(root,ans);
        return ans;
    }

    public void PostOrder(Node root,List<Integer>ls){
        if(root==null)return;
        for(int i=0;i<root.children.size();i++){
            PostOrder(root.children.get(i),ls);
        }

        ls.add(root.val);
    }
}