class Solution {
    public int fib(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        for(int i=0;i<=n;i++){
            int x = helper(i,dp);
            dp[i] = x;
        }

        return dp[n];
    }

    public int helper(int i,int[] dp){
        if(i==0) return 0;
        if(i==1) return 1;
        if(dp[i]!=-1) return dp[i];
        return dp[i] = helper(i-1,dp)+helper(i-2,dp);
    }
}