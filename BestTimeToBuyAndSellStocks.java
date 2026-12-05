class Solution {
    public int maxProfit(int[] prices) {
        int buy = Integer.MAX_VALUE;
        int best = 0;

        for(int i=0; i<prices.length; i++){
            //  get min uptil now
            buy = Math.min(prices[i], buy);
           
        //    For min buy price, calculate profit if sold today
            best = Math.max(best, prices[i] - buy);
        }
        return best;
    }
}
