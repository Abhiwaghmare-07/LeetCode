class Solution {
    int func(int i,int[] coins,int amount,int[][] dp){
        if(i==0){
            if(amount%coins[i]==0) return amount/coins[i];
            else  return (int)1e8;
        }
        if(dp[i][amount]!=-1) return dp[i][amount];
        int notake=0+func(i-1,coins,amount,dp);
        int take=(int)1e8;
        if(coins[i]<=amount){
            take=1+func(i,coins,amount-coins[i],dp);

        }
        return dp[i][amount]=Math.min(take,notake);
    }
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
        for(int i=0;i<n;i++){
     Arrays.fill(dp[i],-1);
     }
        int ans= func(n-1,coins,amount,dp);
        if(ans>=(int)1e8) return -1;
        return ans;
    }
}