class Solution {

    int maxi = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        Pathsum(root);
        return maxi;
    }

    private int Pathsum(TreeNode root) {
        if (root == null) return 0;

        int left = Math.max(0, Pathsum(root.left));
        int right = Math.max(0, Pathsum(root.right));

        maxi = Math.max(maxi, root.val + left + right);

        return root.val + Math.max(left, right);
    }
}