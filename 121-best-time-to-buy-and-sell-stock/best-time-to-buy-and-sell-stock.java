class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int bestBuy = prices[0];

        for(int i=0;i<prices.length;i++){
            bestBuy = Math.min(prices[i],bestBuy);
            int currProfit = prices[i]-bestBuy;
            maxProfit = Math.max(maxProfit,currProfit);
        }

        return maxProfit;
    }
}