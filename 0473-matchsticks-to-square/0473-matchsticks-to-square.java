class Solution {
    public boolean makesquare(int[] matchsticks) {
        int target=0;
        for(int i=0;i<matchsticks.length;i++){
            target+=matchsticks[i];
        }
        if (target % 4 != 0) return false;
        target /= 4;
        Arrays.sort(matchsticks);
        if (matchsticks[matchsticks.length - 1] > target)
            return false;
        return solve(matchsticks,0,0,0,0,matchsticks.length-1,target);
    }
    private boolean solve(int[] matchsticks,int sum1,int sum2,int sum3,int sum4,int idx,int target){
        if (idx < 0) {
            return sum1 == target && sum2 == target && sum3 == target && sum4 == target;
        }
        int curr = matchsticks[idx];
        if (sum1 + curr <= target && solve(matchsticks, sum1 + curr, sum2, sum3, sum4, idx - 1, target))
            return true;
        if (sum2 + curr <= target && sum2 != sum1 && solve(matchsticks, sum1, sum2 + curr, sum3,sum4, idx - 1, target))
            return true;
        if (sum3 + curr <= target && sum3 != sum1 && sum3 != sum2 && solve(matchsticks, sum1, sum2, sum3 + curr, sum4, idx - 1, target))
            return true;
        if (sum4 + curr <= target && sum4 != sum1 && sum4 != sum2 && sum4 != sum3 && solve(matchsticks, sum1, sum2, sum3,sum4 + curr, idx - 1, target))
            return true;
        return false;
    }
}