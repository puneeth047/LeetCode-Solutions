class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int bp=prices[0];
        int n = prices.length;
        for(int i =0;i<n;i++){
            if(prices[i]<bp){
                bp=prices[i];
            }
            int profit = prices[i] - bp;
            maxProfit = Math.max(maxProfit,profit);
        }
        return maxProfit;
    }
}