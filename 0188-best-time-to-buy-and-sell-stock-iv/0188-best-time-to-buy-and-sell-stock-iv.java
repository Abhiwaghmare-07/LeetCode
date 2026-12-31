class Solution {
    public int maxProfit(int k, int[] prices) {
        int n=prices.length;
        int[][][] dp=new int[n+1][2][k+1];
        for(int ind=0;ind<n+1;ind++){
            for(int buy=0;buy<=1;buy++){
                dp[ind][buy][0]=0;
            }
        }
        for(int buy=0;buy<=1;buy++){
            for( int j=0;j<=k;j++){
                dp[n][buy][j]=0;
            }
        }
        for(int i=n-1;i>=0;i--){
            for(int buy=0;buy<=1;buy++){
               
                for(int j=1;j<=k;j++){
                     int profit=0;
                    if(buy==1){
                        profit=Math.max(-prices[i]+dp[i+1][0][j],0+dp[i+1][1][j]);
                    }else{
                        profit=Math.max(prices[i]+dp[i+1][1][j-1],0+dp[i+1][0][j]);
                    }
                    dp[i][buy][j]=profit;
                }
            }
        }
        return dp[0][1][k];
    }
}