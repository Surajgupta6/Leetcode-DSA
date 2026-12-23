class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long result = 0;
        for (int i = 0; i < n; i++) {
            int chIdx = s.charAt(i) - 'a';
            long leftChoices = i - last[chIdx];
            long rightChoices = n - i;

            result += leftChoices * rightChoices;
            last[chIdx] = i;
        }
        return result;
    }
}