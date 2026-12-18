class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] a = new long[n + 1];
        long[] b = new long[n + 1];

        for (int i = 0; i < n; i++) {
            a[i + 1] = a[i] + nums[i];
            b[i + 1] = b[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long current = dp[j] + a[i] * (b[i] - b[j]);

                if (j > 0) {
                    current += (long) k * (b[n] - b[j]);
                }

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n] + (long) k * b[n];
    }
}
