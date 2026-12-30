class Solution {
    public int findMin(int[] nums) {

        // for(int i=0;i<nums.length-1;i++){
        //     if(nums[i]>nums[i+1] )return nums[i+1];
        // }
        // return nums[0];
        // Arrays.sort(nums);
        // return nums[0];

        int l=0,r=nums.length-1;
        while(l<r){
            int mid = l+(r-l)/2;
            if(nums[mid]>nums[r]){
                l = mid+1; 
            }else{
                r=mid;
            }
        }

        return nums[l];
    }
}
