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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> res = new ArrayList<>();

        if (root == null) return res;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        boolean LtoR = true;

        while (!q.isEmpty()) {

            int size = q.size();
            List<Integer> list = new ArrayList<>(Collections.nCopies(size, 0));

            for (int i = 0; i < size; i++) {

                TreeNode node = q.poll();

                int ind = LtoR ? i : size - 1 - i;
                list.set(ind, node.val);

                if (node.left != null)
                    q.offer(node.left);

                if (node.right != null)
                    q.offer(node.right);
            }

            res.add(list);
            LtoR = !LtoR;
        }

        return res;
    }
}