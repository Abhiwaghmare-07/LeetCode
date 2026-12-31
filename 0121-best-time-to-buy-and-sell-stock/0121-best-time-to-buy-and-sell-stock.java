class Solution {
    public int maxProfit(int[] prices) {
        int mini=prices[0];
        int profit=Integer.MIN_VALUE;
        for(int i=1;i<prices.length;i++){
            profit=Math.max(profit,prices[i]-mini);
            mini=Math.min(mini,prices[i]);
        }
        return profit<0?0:profit;
    }
}