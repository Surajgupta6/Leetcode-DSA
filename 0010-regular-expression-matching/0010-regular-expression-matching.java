class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        Boolean dp[][] = new Boolean[m+1][n+1];
        return solve(s,p,0,0,dp);
    }
    private boolean solve(String s,String p,int idx1,int idx2,Boolean[][] dp){
        if(idx1==s.length() && idx2==p.length()){
            return true;
        }
        if(dp[idx1][idx2]!=null){
            return dp[idx1][idx2];
        }
        if(idx2>=p.length()) return false;
        boolean dot = false;
        boolean star = false;
        boolean match = idx1<s.length() && (s.charAt(idx1)== p.charAt(idx2) || p.charAt(idx2)=='.');
        if(idx2<p.length()-1 && p.charAt(idx2+1)=='*'){
            boolean star1 = solve(s,p,idx1,idx2+2,dp);
            star = match && solve(s,p,idx1+1,idx2,dp); 
            return dp[idx1][idx2] = star1 || star;
        }
        return dp[idx1][idx2]= match && solve(s,p,idx1+1,idx2+1,dp);
    }
}