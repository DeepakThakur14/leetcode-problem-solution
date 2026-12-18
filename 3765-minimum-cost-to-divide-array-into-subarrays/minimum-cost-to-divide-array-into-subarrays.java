class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] s = new long[n + 1];
        long[] c = new long[n + 1];

        // Prefix sums
        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        // Monotonic queue for Convex Hull Trick
        int[] q = new int[n + 1];

        int head = 0, tail = 0;

        q[tail++] = 0;

        for (int i = 1; i <= n; i++) {

            long slope = s[i] + k;

            // Remove unnecessary elements from front
            while (tail - head >= 2) {

                int a = q[head];
                int b = q[head + 1];

                if (dp[b] - dp[a] <= slope * (c[b] - c[a])) {
                    head++;
                } else {
                    break;
                }
            }

            // Best previous partition
            int j = q[head];

            dp[i] = dp[j]
                    + s[i] * (c[i] - c[j])
                    + (long) k * (c[n] - c[j]);

            // Maintain lower convex hull
            while (tail - head >= 2) {

                int a = q[tail - 2];
                int b = q[tail - 1];

                if ((dp[b] - dp[a]) * (c[i] - c[b])
                    >= (dp[i] - dp[b]) * (c[b] - c[a])) {

                    tail--;

                } else {
                    break;
                }
            }

            q[tail++] = i;
        }

        return dp[n];
    }
}