import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;

        int[] arr = nums.clone();
        Arrays.sort(arr);

        // Case 1: Two elements + replaced element
        long a = Math.abs((long) arr[0]);
        long b = Math.abs((long) arr[n - 1]);

        long maxAbs1 = Math.max(a, b);
        long maxAbs2 = Math.max(
            Math.min(a, b),
            Math.abs((long) arr[n - 2])
        );

        // Find two largest absolute values
        long[] abs = new long[n];

        for (int i = 0; i < n; i++) {
            abs[i] = Math.abs((long) nums[i]);
        }

        Arrays.sort(abs);

        long ans = 100000L * abs[n - 1] * abs[n - 2];

        // Case 2: Three original elements
        if (n >= 4) {

            long p1 = (long) arr[n - 1] *
                      arr[n - 2] *
                      arr[n - 3];

            long p2 = (long) arr[0] *
                      arr[1] *
                      arr[n - 1];

            ans = Math.max(ans, Math.max(p1, p2));
        }

        return ans;
    }
}