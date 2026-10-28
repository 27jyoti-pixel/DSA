class Solution {
    public int minCost(int[][] grid) {
        int n = grid.length-1;
        int m = grid[0].length-1;
        int[][][] dp = new int[n+1][m+1][1024];
        for(int[][] x : dp){
            for(int[] y : x){
                Arrays.fill(y,-1);
            }
        }
        return helper(grid,0,0,n,m,dp,0);
    }

    public int helper(int[][] grid,int i,int j,int n,int m,int[][][] dp,int temp){
        if(i==n && j==m){
            temp^=grid[i][j];
            return temp;
        }

        if(i>n || j>m){
            return Integer.MAX_VALUE;
        }
        
        temp^=grid[i][j];

        if(dp[i][j][temp]!=-1){
            return dp[i][j][temp];
        }

        return dp[i][j][temp] = Math.min(helper(grid,i+1,j,n,m,dp,temp),helper(grid,i,j+1,n,m,dp,temp));
    }
}