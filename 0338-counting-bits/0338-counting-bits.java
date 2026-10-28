class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n+1];
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        for(int i=1;i<=n;i++){
            ans[i] = helper(i,dp);
        }
        return ans;
    }

    int helper(int i,int[] dp){
        if(i==1) return 1;
        if(i==2) return 1;
        if(dp[i]!=-1) return dp[i];
        return dp[i] = helper(i>>1,dp) + (i&1);
    }
}