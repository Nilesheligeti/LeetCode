class Solution {
    public int mySqrt(int x) {
        if (x == 0 || x == 1) return x;

        int low = 1, high = x, ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Use division to avoid overflow
            if (mid <= x / mid) {
                ans = mid;      // valid answer
                low = mid + 1; // try bigger
            } else {
                high = mid - 1; // too big
            }
        }

        return ans;
    }
}