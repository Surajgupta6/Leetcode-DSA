class Solution {
    int[] dp;
    public int maxProfit(int n, int[][] edges, int[] score) {
        List<List<Integer>> adj = new ArrayList<>();
        dp = new int[1 << n];
        Arrays.fill(dp, -1);
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            indegree[v]++;
        }
        return solve(0, n, indegree, score, adj);
    }

    private int solve(int mask, int n, int[] indegree, int[] score, List<List<Integer>> adj) {
        if (mask == (1 << n) - 1)
            return 0;
        if (dp[mask] != -1) {
            return dp[mask];
        }
        int best = 0;
        int pos = Integer.bitCount(mask) + 1;
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0)
                continue;
            if (indegree[i] != 0)
                continue;
            for (int child : adj.get(i))
                indegree[child]--;
            best = Math.max(best, score[i] * pos + solve(mask | (1 << i), n, indegree, score, adj));
            for (int child : adj.get(i))
                indegree[child]++;
        }
        return dp[mask]=best;
    }
}