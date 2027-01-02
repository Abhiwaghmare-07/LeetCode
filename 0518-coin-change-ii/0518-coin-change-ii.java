class Solution {
      public int func(int i,int amount,int[] coins,int[][] dp){
           if(i==0){
            if(amount %coins[0]==0) return 1;
            else return 0;
           }
           if(dp[i][amount]!=-1) return dp[i][amount];
           int nottake=0+func(i-1,amount,coins,dp);
           int take=0;
           if(coins[i]<=amount){
            take=func(i,amount-coins[i],coins,dp);

           }
           return dp[i][amount]=take+nottake;
      }    
    public int change(int amount, int[] coins) {
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
          for(int i=0;i<n;i++){
               Arrays.fill(dp[i],-1);
         }
           return func(n-1,amount,coins,dp);

            }
}