class Solution {
    int func(int[][] grid,int i,int j,int n,int m,int[][] dp){
        if(i==n-1 && j==m-1) return 1;
        if(i>=n || j>=m) return 0;
        if(grid[i][j]==1) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int down=func(grid,i+1,j,n,m,dp);
        int right=func(grid,i,j+1,n,m,dp);
        return dp[i][j]=down+right;
    }
    public int uniquePathsWithObstacles(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        if(grid[n-1][m-1]==1) return 0;
        int[][] dp=new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
            
        }
        return func(grid,0,0,grid.length,grid[0].length,dp);
    }
}