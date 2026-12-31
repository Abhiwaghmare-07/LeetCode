class Solution {
    boolean func(int[] nums,int sum,int ind,int[][] dp){
        if(sum==0) return true;
        if(ind==0) return sum==nums[0];
        if(dp[ind][sum]!=-1) return dp[ind][sum]==1;
        boolean nottake=func(nums,sum,ind-1,dp);
        boolean take=false;
        if(sum>=nums[ind]){
            take=func(nums,sum-nums[ind],ind-1,dp);
        }
        boolean ans=take || nottake;
        if(ans){
            dp[ind][sum]=1;
        }else{
            dp[ind][sum]=0;
        }
        return ans;
    }
    public boolean canPartition(int[] nums) {
        int totalsum=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            totalsum+=nums[i];
        }
        int val=totalsum/2;
        if(totalsum%2==1) return false;
        int[][] dp=new int[n][val+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return func(nums,val,n-1,dp);
    }
}