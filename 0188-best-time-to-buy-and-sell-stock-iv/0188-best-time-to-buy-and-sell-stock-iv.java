class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n + 1][k + 1];
        for (int i = n - 1; i >= 0; i--) {
            for (int t = 1; t <= k; t++) {
                int buy = 0;
                for (int j = i + 1; j < n; j++) {
                    if (prices[j] > prices[i]) {
                        buy = Math.max(buy, prices[j] - prices[i] + dp[j + 1][t - 1]);
                    }
                }
                int notBuy = dp[i + 1][t];
                dp[i][t] = Math.max(buy, notBuy);
            }
        }
        return dp[0][k];
    }
}

class Solution1 {
    public int maxProfit(int k, int[] prices) {
        int[][] dp = new int[prices.length][k + 1];
        for (int[] arr : dp) {
            Arrays.fill(arr, -1);
        }
        return solve(k, prices, 0, dp);
    }

    private int solve(int k, int[] prices, int idx, int[][] dp) {
        if (k == 0 || idx >= prices.length)
            return 0;

        if (dp[idx][k] != -1) {
            return dp[idx][k];
        }
        int buy = 0;
        for (int j = idx + 1; j < prices.length; j++) {
            if (prices[j] > prices[idx]) {
                buy = Math.max(buy, prices[j] - prices[idx] + solve(k - 1, prices, j, dp));
            }
        }
        int notBuy = solve(k, prices, idx + 1, dp);
        return dp[idx][k] = Math.max(buy, notBuy);
    }
}