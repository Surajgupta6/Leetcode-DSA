class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A=a,B=b,C=c;
        long l= 1,r=2000000000L;
        long ab = lcm(a,b),bc=lcm(b,c);
        long ac= lcm(a,c),abc=lcm(ab,c);
        while(l<r){
            long m = l+(r-l)/2;
            long cnt = m/A + m/b + m/c - m/ab - m/bc - m/ac + m/abc;
            if(cnt>=n){
                r = m;
            }
            else{
                l=m+1;
            }
        }
        return (int)l;
    }
    private long lcm(long a,long b){
        return a/gcd(a,b)*b;
    }
    private long gcd(long a,long b){
        return b == 0 ? a:gcd(b,a%b);
    }
}