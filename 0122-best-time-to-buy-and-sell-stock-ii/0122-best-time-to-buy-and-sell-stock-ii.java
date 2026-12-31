class Solution {
    public int f(int[] prices,int i,int buy,int[][] dp,int n){
        if(i==n) return 0;
        if(dp[i][buy]!=-1) return dp[i][buy];
        int profit=0;
        if(buy==1){
             profit=Math.max(-prices[i]+f(prices,i+1,0,dp,n),0+f(prices,i+1,1,dp,n));
        }else{
            profit=Math.max(prices[i]+f(prices,i+1,1,dp,n),0+f(prices,i+1,0,dp,n));
        }
        return dp[i][buy]=profit;
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][] dp=new int[n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(prices,0,1,dp,n);
    }
}