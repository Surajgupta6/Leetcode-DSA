class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        // Bottom Up 

        // int[] dp=new int[n];
        // Arrays.fill(dp,1);
        // int ans=0;
        // for(int idx = n -1 ;idx>=0;idx--){
        //     for(int i = idx + 1;i<n;i++){
        //         if(nums[i]>nums[idx]){
        //             dp[idx]=Math.max(dp[idx],1+dp[i]);
        //         }
        //     }
        //     ans = Math.max(ans,dp[idx]);
        // }
        // return ans;

        // Optimal (Binary Search)
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            int l = 0;
            int r = list.size();
            while (l < r) {
                int mid = l + (r - l) / 2;
                if (list.get(mid) < num) {
                    l = mid + 1;
                } else{
                    r = mid;
                }
            }
            if(l==list.size()){
                list.add(num);
            }
            else{
                list.set(l,num);
            }
        }
        return list.size();

    }

    // Memo 
    // public int solve(int[] nums,int idx,int dp[]){
    //     if(idx>=nums.length) return 0;
    //     if(dp[idx]!=-1) return dp[idx];
    //     int ans=1;
    //     for(int i=idx;i<nums.length;i++){
    //         if(nums[i]>nums[idx]){
    //             ans=Math.max(solve(nums,i,dp)+1,ans);
    //         }
    //     }
    //     return dp[idx] = ans;
    // }
}