class Solution {
    public int maxArea(int[] heights) {
        // int res=0;
        // for(int i=0;i<heights.length;i++){
        //     int area =0;
        //     for(int j=i+1;j<heights.length;j++){
        //         area= Math.min(heights[i],heights[j]) * (j-i);
        //         res= Math.max(res,area);
        //     }
        // }

        // return res;

        int res = 0;
        int l=0,r=heights.length-1;
        while(l<r){
            int area= Math.min(heights[l],heights[r]) * (r-l);
            res= Math.max(res,area);
            if(heights[l]<=heights[r]){
                 l++;
                 }
            else r--;
        }
        return res; 
    }
}
