class Solution {
    public int largestPathValue(String colors, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        int n = colors.length();
        int[] indegree = new int[n];
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge:edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            indegree[v]++;
        }
        int[][] dp = new int[n][26];
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                queue.offer(i);
                dp[i][colors.charAt(i)-'a'] = 1;
            }
        }
        int processed = 0;
        int ans = 0;
        while(!queue.isEmpty()){
            int node = queue.poll();
            processed++;
            for(int c=0;c<26;c++){
                ans=Math.max(ans,dp[node][c]);
            }
            for (int nei : adj.get(node)) {
                for (int c = 0; c < 26; c++) {
                    int count = dp[node][c];
                    if (colors.charAt(nei) - 'a' == c) {
                        count++;
                    }
                    dp[nei][c] = Math.max(dp[nei][c], count);
                }
                indegree[nei]--;
                if (indegree[nei] == 0) {
                    queue.offer(nei);
                }
            }
        }
        if (processed != n) {
            return -1;
        }
        return ans;
    }
}