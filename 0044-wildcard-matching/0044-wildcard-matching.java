class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[m][n] = true;
        for (int j = n - 1; j >= 0; j--) {
            if (p.charAt(j) == '*') {
                dp[m][j] = dp[m][j + 1];
            }
            else{
                dp[m][j] = false;
            }
        }
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                if(p.charAt(j)=='*'){
                    dp[i][j]=dp[i][j+1] || dp[i+1][j];
                }
                else if (p.charAt(j)=='?'){
                    dp[i][j]=dp[i+1][j+1];
                }
                else if(s.charAt(i)==p.charAt(j)){
                    dp[i][j]=dp[i+1][j+1];
                }
                else{
                    dp[i][j]=false;
                }
            }
        }
        return dp[0][0];
    }

    private boolean solve(String s, String p, int idx1, int idx2, Boolean[][] dp) {
        if (idx1 == s.length() && idx2 == p.length()) {
            return true;
        }
        if (dp[idx1][idx2] != null) {
            return dp[idx1][idx2];
        }
        if (idx2 == p.length())
            return false;

        if (idx1 == s.length()) {
            if (p.charAt(idx2) == '*') {
                return solve(s, p, idx1, idx2 + 1, dp);
            }
            return false;
        }

        boolean star = false;
        boolean question = false;
        boolean common = false;
        if (p.charAt(idx2) == '*') {
            star = solve(s, p, idx1, idx2 + 1, dp) || (idx1 < s.length() && solve(s, p, idx1 + 1, idx2, dp));
        } else if (idx1 >= s.length()) {
            return false;
        } else if (p.charAt(idx2) == '?') {
            question = solve(s, p, idx1 + 1, idx2 + 1, dp);
        } else if (s.charAt(idx1) == p.charAt(idx2)) {
            common = solve(s, p, idx1 + 1, idx2 + 1, dp);
        }
        return dp[idx1][idx2] = star || common || question;
    }
}