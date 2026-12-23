class Solution {
    public int nthUglyNumber(int n) {
        long[] arr = new long[n+1];
        int i2,i3,i5;
        i2=i3=i5=1;
        arr[1]=1L;
        for(int i=2;i<=n;i++){
            long i2Ugly = arr[i2]*2;
            long i3Ugly = arr[i3]*3;
            long i5Ugly = arr[i5]*5;
            long minUglyNum = Math.min(i2Ugly,Math.min(i3Ugly,i5Ugly));
            arr[i]=minUglyNum;
            if(minUglyNum == i2Ugly){
                i2++;
            }
            if(minUglyNum == i3Ugly){
                i3++;
            }
            if(minUglyNum == i5Ugly){
                i5++;
            }
        }
        return (int) arr[n];
    }
}