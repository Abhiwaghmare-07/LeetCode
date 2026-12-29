class Solution {
    public int func(int[] temp,int idx,int[] dp){
        if(idx==0) return temp[idx];
        if(idx<0) return 0;
        if(dp[idx]!=-1) return dp[idx];
        int take=temp[idx]+func(temp,idx-2,dp);
        int ntake=0+func(temp,idx-1,dp);
        return dp[idx]=Math.max(take,ntake);
    } 

    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return  nums[0];
        if(n==2) return Math.max(nums[0],nums[1]);
        int[] temp1=new int[n-1];
        int[] temp2=new int[n-1];
        for(int i=1;i<n;i++){
          
            temp1[i-1]=nums[i];
        }
        for(int i=0;i<n;i++){
            if(i==n-1) continue;
            temp2[i]=nums[i];
        }
        int[] dp1=new int[n-1];
        int[] dp2=new int[n-1];
        Arrays.fill(dp1,-1);
         Arrays.fill(dp2,-1);
        int ans1=func(temp1,n-2,dp1);
       int ans2=func(temp2,n-2,dp2);

        return Math.max(ans1,ans2);
    }
}