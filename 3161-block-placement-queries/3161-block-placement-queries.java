class Solution {

    int[] tree;
    int n;

    void update(int node, int start, int end, int idx, int val) {
        if (start == end) {
            tree[node] = val;
            return;
        }

        int mid = (start + end) / 2;

        if (idx <= mid)
            update(node * 2, start, mid, idx, val);
        else
            update(node * 2 + 1, mid + 1, end, idx, val);

        tree[node] = Math.max(tree[node * 2], tree[node * 2 + 1]);
    }

    int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return Math.max(
                query(node * 2, start, mid, l, r),
                query(node * 2 + 1, mid + 1, end, l, r));
    }

    public java.util.List<Boolean> getResults(int[][] queries) {

        int MAX = 50000;

        n = MAX + 2;
        tree = new int[4 * n];

        TreeSet<Integer> obstacles = new TreeSet<>();
        obstacles.add(0);

        for (int[] q : queries) {
            if (q[0] == 1)
                obstacles.add(q[1]);
        }

        for (int pos : obstacles) {
            Integer prev = obstacles.lower(pos);

            if (prev != null) {
                update(1, 0, n - 1, pos, pos - prev);
            }
        }

        java.util.ArrayList<Boolean> ans = new java.util.ArrayList<>();

        for (int i = queries.length - 1; i >= 0; i--) {

            int[] q = queries[i];

            if (q[0] == 2) {

                int x = q[1];
                int sz = q[2];

                Integer prev = obstacles.floor(x);

                int best = query(1, 0, n - 1, 0, prev);

                best = Math.max(best, x - prev);

                ans.add(best >= sz);

            } else {

                int x = q[1];

                Integer left = obstacles.lower(x);
                Integer right = obstacles.higher(x);

                obstacles.remove(x);

                if (right != null) {
                    update(1, 0, n - 1, right, right - left);
                }
            }
        }

        java.util.Collections.reverse(ans);
        return ans;
    }
}