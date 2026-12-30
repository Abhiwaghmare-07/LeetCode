class Solution {
    int func(int i,int j1,int j2,int[][] grid,int n,int m, int[][][] dp){
        if(j1<0 || j2<0 || j1 >=m || j2>=m){
            return (int)-1e8;
        }
        if(i==n-1){
            if(j1==j2) return grid[i][j1];
            else{
                return grid[i][j1]+grid[i][j2];
            }
        }
        if(dp[i][j1][j2] != -1) return dp[i][j1][j2];
        int maxi=(int) -1e8;
        for(int i1=-1;i1<=1;i1++){
            for(int j=-1;j<=1;j++){
                int value=0;
                if(j1==j2) value=grid[i][j1];
                else{
                    value=grid[i][j1]+grid[i][j2];
                }
                value+=func(i+1,j1+i1,j2+j,grid,n,m,dp);
                maxi=Math.max(value,maxi);
            }
        }
        return dp[i][j1][j2]=maxi;
            }
    public int cherryPickup(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][][] dp=new int[n][m][m];
           for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return func(0,0,grid[0].length-1,grid,grid.length,grid[0].length,dp);
    }
}