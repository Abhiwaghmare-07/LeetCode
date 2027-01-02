class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        ArrayList<Integer> li=new ArrayList<>();
        li.add(nums[0]);
        for(int i=1;i<n;i++){
              if(nums[i]>li.get(li.size()-1)){
                li.add(nums[i]);
              }else{
                int low=0;
                int high=li.size()-1;
                while(low<high){
                    int mid=(low+high)/2;
                    if(li.get(mid)<nums[i]){
                         low=mid+1;
                    }else{
                        high=mid;
                    }
                }
                li.set(low,nums[i]);
              }
        }
        return li.size();
    }
}