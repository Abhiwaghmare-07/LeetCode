class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size();
        int[][] dp=new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                if(i==0 && j==0) dp[i][j]=triangle.get(i).get(j);
                else{
                    int diagonal=(int)1e9;
                     int up=(int)1e9;
                     if(i>0 && j < i) up=triangle.get(i).get(j)+dp[i-1][j];
                     if(j>0 && i>0) diagonal=triangle.get(i).get(j)+dp[i-1][j-1];

                     dp[i][j]=Math.min(up,diagonal);
                }
            }
        }
   int ans=Integer.MAX_VALUE;

        for(int j=0;j<n;j++){
            ans=Math.min(ans,dp[n-1][j]);
        }

        return ans;
    }
}