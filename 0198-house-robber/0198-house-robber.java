class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        
        int[] dp=new int[n];
        dp[0]=nums[0];
        for(int i=1;i<n;i++){
            
               int peek=nums[i];
                if(i>1) peek=peek+dp[i-2];
           
           int notpeek=0+dp[i-1];
           dp[i]=Math.max(peek,notpeek);
        }
        return dp[n-1];
    }
}