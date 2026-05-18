class Solution {
    public int climbStairs(int n) {
            // Base cases:
        // n = 1 -> 1 way
        // n = 2 -> 2 ways
        if (n <= 2) {
            return n;
        }

        // This follows Fibonacci sequence:
        // ways(n) = ways(n-1) + ways(n-2)
        int first = 1;   // ways to climb 1 step
        int second = 2;  // ways to climb 2 steps

        for (int i = 3; i <= n; i++) {
            int current = first + second;
            first = second;
            second = current;
        }

        return second;
    }
}