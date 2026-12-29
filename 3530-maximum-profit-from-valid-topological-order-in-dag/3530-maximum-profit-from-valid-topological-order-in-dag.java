
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int total = 1 << n;

        int[] pre = new int[n];

        for (int[] edge : edges) {
            pre[edge[1]] |= (1 << edge[0]);
        }

        long[] dp = new long[total];
        Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 &&
                    (pre[i] & mask) == pre[i]) {

                    int newMask = mask | (1 << i);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + (long) score[i] * pos
                    );
                }
            }
        }

        return (int) dp[total - 1];
    }
}
