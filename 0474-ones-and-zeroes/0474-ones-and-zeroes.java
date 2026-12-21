class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int len = strs.length;
        int[][] dp = new int[m+1][n+1];
        for (int i = 0; i < len; i++) {
            int zeroCount = 0;
            int oneCount = 0;
            for (int j = 0; j < strs[i].length(); j++) {
                if (strs[i].charAt(j) == '0') {
                    zeroCount++;
                } else {
                    oneCount++;
                }
            }
            for(int j=m;j>=zeroCount;j--){
                for(int k=n;k>=oneCount;k--){
                    dp[j][k]=Math.max(1+dp[j-zeroCount][k-oneCount],dp[j][k]);
                }
            }
            
        }
        return dp[m][n];
    }
}

class Solution1 {
    public int findMaxForm(String[] strs, int m, int n) {
        int len = strs.length;
        int[][] freqMap = new int[len][2];
        int[][][] dp = new int[len][m+1][n+1];
        for (int[][] arr : dp) {
            for (int[] row : arr) {
                Arrays.fill(row, -1);
            }
        }
        for (int i = 0; i < len; i++) {
            int zeroCount = 0;
            int oneCount = 0;
            for (int j = 0; j < strs[i].length(); j++) {
                if (strs[i].charAt(j) == '0') {
                    zeroCount++;
                } else {
                    oneCount++;
                }
            }
            freqMap[i][0] = zeroCount;
            freqMap[i][1] = oneCount;
        }
        return solve(freqMap, m, n, 0,dp);
    }

    private int solve(int[][] freqMap, int m, int n, int idx,int[][][] dp) {
        if (idx >= freqMap.length)
            return 0;
        if(dp[idx][m][n]!=-1){
            return dp[idx][m][n];
        }
        int take = 0;
        if (m >= freqMap[idx][0] && n >= freqMap[idx][1]) {
            take = 1 + solve(freqMap, m - freqMap[idx][0], n - freqMap[idx][1], idx + 1,dp);
        }
        int skip = solve(freqMap, m, n, idx + 1,dp);
        return dp[idx][m][n]=Math.max(take, skip);
    }
}