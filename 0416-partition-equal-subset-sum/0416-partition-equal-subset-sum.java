class Solution {
   
    public boolean canPartition(int[] nums) {
        int totalsum=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            totalsum+=nums[i];
        }
        int val=totalsum/2;
        if(totalsum%2==1) return false;
        boolean[][] dp=new boolean[n][val+1];
        for(int i=0;i<n;i++){
            dp[i][0]=true;
        }
           if(nums[0]<=val)dp[0][nums[0]]=true;
         for(int i=1;i<n;i++){
            for(int target=1;target<=val;target++){
                boolean nottake=dp[i-1][target];
                boolean take=false;
                if(target>=nums[i]){
                   take=dp[i-1][target-nums[i]];
                }
                dp[i][target]=take || nottake;
            }
         }
        return dp[n-1][val];
    }
}