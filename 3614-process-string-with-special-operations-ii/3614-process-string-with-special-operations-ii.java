class Solution {
    public char processStr(String s, long k) {
        int n = s.length();
        long[] len = new long[n];

        long cur = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                cur++;
            } else if (ch == '*') {
                if (cur > 0) cur--;
            } else if (ch == '#') {
                cur *= 2;
            } else { // '%'
                // length unchanged
            }

            len[i] = cur;
        }

        if (k >= cur) return '.';

        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);

            long prevLen = (i == 0) ? 0 : len[i - 1];
            long currLen = len[i];

            if (ch >= 'a' && ch <= 'z') {
                if (k == currLen - 1) {
                    return ch;
                }
            } else if (ch == '#') {
                if (prevLen > 0 && k >= prevLen) {
                    k -= prevLen;
                }
            } else if (ch == '%') {
                k = currLen - 1 - k;
            }

            // Move to the state before operation i
        }

        return '.';
    }
}