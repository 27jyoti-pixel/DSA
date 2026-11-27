class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];
        for(int[] x : dp){
            Arrays.fill(x,-1);
        }
        return helper(amount,coins,0,dp);   
    }

    public int helper(int amount,int[] coins,int i,int[][] dp){
        if(i>=coins.length || i<0) return 0;
        if(amount==0) return 1;

        if(dp[i][amount]!=-1) return dp[i][amount];
        int take = 0;
        if(amount>=coins[i]){
            take = helper(amount-coins[i],coins,i,dp);
        }

        int notTake = helper(amount,coins,i+1,dp);
        return dp[i][amount] = take+notTake;
    }
}