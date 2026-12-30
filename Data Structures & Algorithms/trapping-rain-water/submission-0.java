class Solution {
    public int trap(int[] height) {
        int[] maxLeft = new int[height.length];
        maxLeft[0] = 0;
        int maxL=0;
        for(int i=0;i<height.length-1;i++){
            maxL = Math.max(maxL,height[i]);
            maxLeft[i+1] = maxL;
        }
        int[] maxRight = new int[height.length];
        maxRight[maxRight.length -1] = 0;
        int maxR=0;
        for(int i=height.length-1;i>0;i--){
            maxR = Math.max(maxR,height[i]);
            maxRight[i-1] = maxR;
        }

        int vol =0;
        for(int i=0;i<height.length;i++){
            int currVol = Math.min(maxRight[i],maxLeft[i]) - height[i];
            vol += Math.max(currVol, 0);
        }

        return vol;

        
    }
}
