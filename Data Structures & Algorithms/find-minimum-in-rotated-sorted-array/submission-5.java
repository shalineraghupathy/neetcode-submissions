class Solution {
    public int findMin(int[] nums) {

        // for(int i=0;i<nums.length-1;i++){
        //     if(nums[i]>nums[i+1] )return nums[i+1];
        // }
        // return nums[0];
        // Arrays.sort(nums);
        // return nums[0];

        int l=0,r=nums.length-1, mid = l+(r-l)/2;
        int res=nums[mid];
        while(l<r){
            mid = l+(r-l)/2;
            if(nums[mid]>=nums[l]){
                l = mid+1; 
            }else if(nums[mid]<nums[l]){
                r=mid-1;
            }

            res= Math.min(res,nums[mid]);
        }

        return res;
    }
}
