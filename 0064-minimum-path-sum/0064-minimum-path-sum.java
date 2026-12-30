class Solution {
    public int func(int[][] grid,int i,int j,int n,int m,int[][] dp){
        if(i==n-1 && j==m-1) return grid[i][j];
        if(i>=n || j>=m) return (int)1e9;
        if(dp[i][j]!=-1) return dp[i][j];
        int sum1=grid[i][j]+func(grid,i+1,j,n,m,dp);
        int sum2=grid[i][j]+func(grid,i,j+1,n,m,dp);
        return dp[i][j]=Math.min(sum1,sum2);
    }
    public int minPathSum(int[][] grid) {
        int[][] dp=new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return func(grid,0,0,grid.length,grid[0].length,dp);
    }
}