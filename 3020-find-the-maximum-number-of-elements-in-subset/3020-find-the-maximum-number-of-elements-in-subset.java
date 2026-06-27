import java.util.*;

class Solution {
    public int maximumLength(int[] nums) {

        HashMap<Long, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put((long) num, freq.getOrDefault((long) num, 0) + 1);
        }

        int ans = 1;

        // Special case for 1
        if (freq.containsKey(1L)) {
            int cnt = freq.get(1L);
            ans = Math.max(ans, (cnt % 2 == 0) ? cnt - 1 : cnt);
        }

        for (long start : freq.keySet()) {

            if (start == 1) continue;

            long cur = start;
            int len = 0;

            while (true) {

                Integer cnt = freq.get(cur);

                if (cnt == null) break;

                if (cnt >= 2) {
                    len += 2;

                    // Cannot continue to next square, so current becomes the peak
                    if (cur > 1000000000L / cur || !freq.containsKey(cur * cur)) {
                        len--;
                        break;
                    }

                    cur = cur * cur;
                } else {
                    len++;
                    break;
                }
            }

            ans = Math.max(ans, len);
        }

        return ans;
    }
}