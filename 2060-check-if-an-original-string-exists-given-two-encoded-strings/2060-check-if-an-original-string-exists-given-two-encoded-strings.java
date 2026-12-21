class Solution {
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        dp = new Boolean[s1.length() + 1][s2.length() + 1][2000];

        return solve(s1, s2, 0, 0, 1000);
    }

    public boolean solve(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        boolean ans = false;

        // Process digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < Math.min(i + 3, s1.length())
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(s1, s2, k + 1, j, diff + num)) {
                    ans = true;
                }
            }
        }

        // Process digits in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < Math.min(j + 3, s2.length())
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(s1, s2, i, k + 1, diff - num)) {
                    ans = true;
                }
            }
        }

        // Extra characters represented by s1
        else if (diff > 1000 && j < s2.length()) {
            if (!Character.isDigit(s2.charAt(j))) {
                ans = solve(s1, s2, i, j + 1, diff - 1);
            }
        }

        // Extra characters represented by s2
        else if (diff < 1000 && i < s1.length()) {
            if (!Character.isDigit(s1.charAt(i))) {
                ans = solve(s1, s2, i + 1, j, diff + 1);
            }
        }

        // Both sides are aligned
        else if (i < s1.length() && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && !Character.isDigit(s1.charAt(i))
                && !Character.isDigit(s2.charAt(j))) {

            ans = solve(s1, s2, i + 1, j + 1, diff);
        }

        return dp[i][j][diff] = ans;
    }
}
