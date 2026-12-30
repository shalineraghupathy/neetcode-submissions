class Solution {
    public int maxProfit(int[] prices) {
        // int max=0,minprice = prices[0];

        // for(int i=0;i<prices.length;i++){
        //     int profit = prices[i] - minprice;
        //     max = Math.max(max,profit);
        //     minprice = Math.min(minprice,prices[i]);
        // }

        // return max;
        int l=0,r=1,maxP=0;
        while(r<prices.length){
            if(prices[l]<prices[r]){
                int profit = prices[r] - prices[l];
                maxP = Math.max(maxP,profit);
            }else{
                l=r;
            }
            r++;
        }
        
        
    return maxP;
    }
}
