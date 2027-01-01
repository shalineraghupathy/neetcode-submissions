


class Solution {
    public int maxProfit(int[] prices) {

        int maxp=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                maxp+= prices[i] - prices[i-1];
            }
        }

        return maxp;

    }
}




























// class Solution {
//     public int maxProfit(int[] prices) {
//         // int l=0,r=1,maxp=0;
//         // while(r<prices.length){
//         //     int profit=0;
//         //     if(prices[l]<prices[r]){
//         //         profit = prices[r]-prices[l];
//         //         maxp+=profit;
//         //     }
//         //     l=r;
//         //     r++;
//         // }

//         int maxp=0;
//         for(int i=1;i<prices.length;i++){
//             if(prices[i]>prices[i-1]){
//                 maxp+= prices[i] - prices[i-1];
//             }
//         }

//         return maxp;
        
//     }
// }