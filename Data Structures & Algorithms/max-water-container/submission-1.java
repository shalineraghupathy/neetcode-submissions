class Solution {
    public int maxArea(int[] heights) {
        int res=0;
        for(int i=0;i<heights.length;i++){
            int area =0;
            for(int j=i+1;j<heights.length;j++){
                area= Math.min(heights[i],heights[j]) * (j-i);
                res= Math.max(res,area);
            }
        }

        return res;
        
    }
}
