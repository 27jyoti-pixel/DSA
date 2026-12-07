class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] dp = new int[n][m];
        for(int[] x : dp){
            Arrays.fill(x,-1);
        }

        return helper(grid,dp,0,0,n,m);
    }

    public int helper(int[][] grid,int[][] dp,int i,int j,int n,int m){
        if(i==n-1 && j==m-1){
            return grid[i][j];
        }

        if(i>=n || j>=m){
            return Integer.MAX_VALUE;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        int r = helper(grid,dp,i,j+1,n,m);
        int d = helper(grid,dp,i+1,j,n,m);
        return dp[i][j] = grid[i][j]+Math.min(r,d);
    }
}