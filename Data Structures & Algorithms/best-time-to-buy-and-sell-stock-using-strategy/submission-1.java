class Solution {
    public long maxProfit(int[] prices, int[] strategy, int k) {
        int n = prices.length;
        long profit[] = new long[n+1];
        long price[] = new long[n+1];

        for(int i=0;i<n;i++){
            profit[i+1] = profit[i] +(long) prices[i]* strategy[i];
            price[i+1] = price[i] + prices[i]; 
        }

        long res = profit[n];
        for(int i=0;i+k<=n;i++){
            long sold = price[i+k] - price[i+k/2];
            res = Math.max(res,profit[n]-(profit[i+k]-profit[i])+sold);
        }
        return res;
































        // int n=prices.length;
        // long[] profit = new long[n+1];
        // long[] price = new long[n+1];
        // for(int i=0;i<n;i++){
        //     profit[i+1] = profit[i] + (long) prices[i]*strategy[i];
        //     price[i+1] = price[i] + prices[i];
        // }

        // long res= profit[n];
        // for(int i=0;i+k<=n;i++){
        //     long sold = price[i+k] - price[i+k/2];
        //     res = Math.max(res,profit[n] - (profit[i+k] - profit[i]) + sold );
        // }

        // return res;

    }
}
