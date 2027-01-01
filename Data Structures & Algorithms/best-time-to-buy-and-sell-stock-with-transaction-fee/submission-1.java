class Solution {
    public int maxProfit(int[] prices, int fee) {
        // int l=0,r=1,maxp=0;
        // while(r<prices.length){
        //     if(prices[l]<prices[r] && prices[r]-prices[l]>fee){
        //         maxp+= prices[r]-prices[l] - fee;
        //         l=r;
        //     }
        //     r++;
        // }

        // return maxp;

        int cash =0;
        int hold = -prices[0];
        for(int i=1;i<prices.length;i++){
             cash= Math.max(cash, hold+prices[i]-fee);
             hold = Math.max(hold,cash-prices[i]);
        }

        return cash;

    }
}
