class Solution {
    public long sumAndMultiply(int n) {
        long x = 0;
        int sum = 0;

        int[] digits = new int[10];
        int idx = 0;
        int temp = n;

        if (n == 0) return 0;

        while (temp > 0) {
            digits[idx++] = temp % 10;
            temp /= 10;
        }

        for (int i = idx - 1; i >= 0; i--) {
            if (digits[i] != 0) {
                x = x * 10 + digits[i];
                sum += digits[i];
            }
        }

        return x * sum;
    }
}