class Solution {
    static final int MOD = 1_000_000_007;

    public int[] sumAndMultiply(String s, int[][] queries) {
        int n = s.length();

        // non-zero digits
        int[] digit = new int[n];
        int[] pos = new int[n];
        int m = 0;

        // map original index -> compressed index
        int[] firstRight = new int[n];
        int[] lastLeft = new int[n];

        int last = -1;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != '0') last = m++;
            lastLeft[i] = last;
        }

        m = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != '0') {
                digit[m] = s.charAt(i) - '0';
                pos[m] = i;
                m++;
            }
        }

        int nxt = m;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) != '0') nxt = lastLeft[i];
            firstRight[i] = nxt;
        }

        long[] pow10 = new long[m + 1];
        pow10[0] = 1;
        for (int i = 1; i <= m; i++)
            pow10[i] = pow10[i - 1] * 10 % MOD;

        long[] prefNum = new long[m + 1];
        long[] prefSum = new long[m + 1];

        for (int i = 0; i < m; i++) {
            prefNum[i + 1] = (prefNum[i] * 10 + digit[i]) % MOD;
            prefSum[i + 1] = prefSum[i] + digit[i];
        }

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int l = queries[i][0];
            int r = queries[i][1];

            int L = firstRight[l];
            int R = lastLeft[r];

            if (L == -1 || R == -1 || L > R || L >= m || R >= m) {
                ans[i] = 0;
                continue;
            }

            int len = R - L + 1;

            long x = (prefNum[R + 1]
                    - prefNum[L] * pow10[len] % MOD
                    + MOD) % MOD;

            long sum = prefSum[R + 1] - prefSum[L];

            ans[i] = (int) (x * (sum % MOD) % MOD);
        }

        return ans;
    }
}