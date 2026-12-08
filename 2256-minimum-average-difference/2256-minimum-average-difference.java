class Solution {
    public int minimumAverageDifference(int[] nums) {
        int result = -1;
        int n=nums.length;
        long min=Long.MAX_VALUE;
        long sum = 0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        long prefixsum=0;
        for(int i=0;i<n;i++){
            prefixsum+=nums[i];
            long leftAvg = prefixsum / (i + 1);
            long rightAvg = 0;
            int deno2 = n - i - 1;
            if (deno2 != 0) {
                rightAvg = (sum - prefixsum) / deno2;
            }
            long avg = Math.abs(leftAvg - rightAvg);
            if(avg<min){
                result=i;
                min=avg;
            }
        }
        return result;
    }
}