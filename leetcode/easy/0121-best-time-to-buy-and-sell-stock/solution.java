class Solution {
    public int maxProfit(int[] prices) {
        
        int maxiProfit = 0;
        int buy = Integer.MAX_VALUE;

        for(int i=0; i<prices.length; i++){
            if(prices[i] < buy) {
                buy = prices[i];
            }
            else{
                int profit = prices[i] - buy;
                maxiProfit = Math.max(maxiProfit, profit);
            }
        }

        return maxiProfit;
    }
}