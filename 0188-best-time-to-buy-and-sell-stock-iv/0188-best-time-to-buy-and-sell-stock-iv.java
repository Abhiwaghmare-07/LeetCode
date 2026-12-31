class Solution {
    int func(int ind,int buy,int k,int[] prices,int[][][] dp,int n){
        if(ind==n || k==0) return 0;
        if(dp[ind][buy][k]!=-1) return dp[ind][buy][k];
        int profit=0;
        if(buy==1){
                profit=Math.max(-prices[ind]+func(ind+1,0,k,prices,dp,n),0+func(ind+1,1,k,prices,dp,n));
        }else{
            profit=Math.max(prices[ind]+func(ind+1,1,k-1,prices,dp,n),0+func(ind+1,0,k,prices,dp,n));
        }
        return dp[ind][buy][k]=profit;
    }
    public int maxProfit(int k, int[] prices) {
        int n=prices.length;
        int[][][] dp=new int[n][2][k+1];
        for(int i=0;i<n;i++){
            for(int buy=0;buy<=1;buy++){
                Arrays.fill(dp[i][buy],-1);
            }
        }
        return func(0,1,k,prices,dp,n);
    }
}