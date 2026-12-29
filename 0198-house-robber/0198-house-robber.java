class Solution {
    int fun(int[] nums,int i,int[] dp){
        if(i<0) return 0;
        if(i==0) return nums[i];
        if(dp[i]!=-1) return dp[i];
        int peek=nums[i]+fun(nums,i-2,dp);
        int notpeek=0+fun(nums,i-1,dp);
        return dp[i]=Math.max(peek,notpeek);
    }
    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return fun(nums,n-1,dp);
    }
}