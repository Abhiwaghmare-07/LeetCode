class Solution {
    public int func(int[] prices,int i,int buy,int n,int[][][] dp,int cap){
        if(i==n || cap==0) return 0;
        if(dp[i][buy][cap]!=-1) return dp[i][buy][cap];
        int profit=0;
        if(buy==1){
            profit=Math.max(-prices[i]+func(prices,i+1,0,n,dp,cap),0+func(prices,i+1,1,n,dp,cap));
        }else{
            profit=Math.max(prices[i]+func(prices,i+1,1,n,dp,cap-1),0+func(prices,i+1,0,n,dp,cap));
        }
        return dp[i][buy][cap]=profit;
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][][] dp=new int[n][2][3];
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
            Arrays.fill(dp[i][j],-1);
            }
        }
        return func(prices,0,1,n,dp,2);
    }
}