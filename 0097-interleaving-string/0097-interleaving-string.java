class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();
        if(m + n != s3.length()) return false;
        boolean[] dp = new boolean[n+1];
        dp[n]=true;
        for (int j = n - 1; j >= 0; j--) {
            dp[j] = dp[j + 1] && s2.charAt(j) == s3.charAt(m + j);
        }
        for(int i = m-1;i>=0;i--){
            dp[n] = dp[n] && s1.charAt(i) == s3.charAt(i + n);
            for(int j=n-1;j>=0;j--){
                boolean take1 = s1.charAt(i)==s3.charAt(j+i) && dp[j];
                boolean take2 = s2.charAt(j)==s3.charAt(j+i) && dp[j+1];
                dp[j] = take1 || take2 ;
            }
        }
        return dp[0];
    }
    // Bottom UP 

    // public boolean isInterleave(String s1, String s2, String s3) {
    //     int m = s1.length();
    //     int n = s2.length();
    //     if(m + n != s3.length()) return false;
    //     boolean[][] dp = new boolean[m+1][n+1];
    //     dp[m][n]=true;
    //     for(int i=m;i>=0;i--){
    //         for(int j=n;j>=0;j--){
    //             if(i==m && j==n) continue;
    //             boolean take1 = false;
    //             boolean take2 = false;
    //             if(i < m && s1.charAt(i)==s3.charAt(j+i)){
    //                 take1 = dp[i+1][j];
    //             }        
    //             if(j < n && s2.charAt(j)==s3.charAt(j+i)){
    //                 take2 = dp[i][j+1];
    //             }  
    //             dp[i][j] = take1 || take2 ;
    //         }
    //     }
    //     return dp[0][0];
    // } 

    // Top Down Memo
    private boolean solve(String s1,String s2,int idx1,int idx2,String s3,Boolean dp[][]){
        if(idx1==s1.length() && idx2==s2.length()) return true;
        if(dp[idx1][idx2]!=null){
            return dp[idx1][idx2];
        }
        if(idx2==s2.length() && idx1<s1.length()){
            return dp[idx1][idx2]=s3.charAt(idx1+idx2)==s1.charAt(idx1) && solve(s1,s2,idx1+1,idx2,s3,dp);
        }
        if(idx1==s1.length() && idx2<s2.length()){
            return dp[idx1][idx2]=s3.charAt(idx2+idx1)==s2.charAt(idx2) && solve(s1,s2,idx1,idx2+1,s3,dp);
        }
        boolean take1 = false;
        boolean take2 = false;
        if(s1.charAt(idx1)==s3.charAt(idx2+idx1)){
            take1 = solve(s1,s2,idx1+1,idx2,s3,dp);
        }        
        if(s2.charAt(idx2)==s3.charAt(idx2+idx1)){
            take2 = solve(s1,s2,idx1,idx2+1,s3,dp);
        }  
        return dp[idx1][idx2]=take1 || take2 ;
    }
}