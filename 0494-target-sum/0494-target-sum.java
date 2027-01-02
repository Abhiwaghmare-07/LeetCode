class Solution {
    int ways(int i,int[] coins,int target){
    if(i==0){
            if(coins[0]==0 && target==0) return 2;
            else if(target==0  || coins[0]==target) return 1;
            else return 0;
        }
        int nottake=ways(i-1,coins,target);
        int take=0;
        if(coins[i]<=target){
            take=ways(i-1,coins,target-coins[i]);
        }
        return nottake+take;
    }
    public int findTargetSumWays(int[] coins, int amount) {
        int n=coins.length;
        int d=Math.abs(amount);
        int totalSum=0;
        for(int i=0;i<coins.length;i++){
            totalSum+=coins[i];
        }
        if(totalSum-d <0 || (totalSum-d)%2!=0) return 0;

     int val=(totalSum-d)/2;
     return ways(n-1,coins,val);
    }
}