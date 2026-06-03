import java.util.*;

class Solution {

    public int earliestFinishTime(int[] landStartTime, int[] landDuration,
                                  int[] waterStartTime, int[] waterDuration) {

        long ans1 = solve(landStartTime, landDuration,
                          waterStartTime, waterDuration);

        long ans2 = solve(waterStartTime, waterDuration,
                          landStartTime, landDuration);

        return (int)Math.min(ans1, ans2);
    }

    private long solve(int[] firstStart, int[] firstDur,
                       int[] secondStart, int[] secondDur) {

        int n = firstStart.length;
        int m = secondStart.length;

        int[][] rides = new int[m][2];

        for (int i = 0; i < m; i++) {
            rides[i][0] = secondStart[i];
            rides[i][1] = secondDur[i];
        }

        Arrays.sort(rides, (a, b) -> Integer.compare(a[0], b[0]));

        int[] starts = new int[m];
        long[] prefixMinDur = new long[m];
        long[] suffixMinStartPlusDur = new long[m];

        for (int i = 0; i < m; i++) {
            starts[i] = rides[i][0];
        }

        prefixMinDur[0] = rides[0][1];
        for (int i = 1; i < m; i++) {
            prefixMinDur[i] =
                Math.min(prefixMinDur[i - 1], rides[i][1]);
        }

        suffixMinStartPlusDur[m - 1] =
            (long)rides[m - 1][0] + rides[m - 1][1];

        for (int i = m - 2; i >= 0; i--) {
            suffixMinStartPlusDur[i] =
                Math.min(suffixMinStartPlusDur[i + 1],
                        (long)rides[i][0] + rides[i][1]);
        }

        long answer = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            long finishFirst =
                (long)firstStart[i] + firstDur[i];

            int idx = upperBound(starts, finishFirst);

            // Case 1: second ride already open
            if (idx > 0) {
                answer = Math.min(
                    answer,
                    finishFirst + prefixMinDur[idx - 1]
                );
            }

            // Case 2: wait for second ride to open
            if (idx < m) {
                answer = Math.min(
                    answer,
                    suffixMinStartPlusDur[idx]
                );
            }
        }

        return answer;
    }

    private int upperBound(int[] arr, long target) {

        int left = 0;
        int right = arr.length;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}