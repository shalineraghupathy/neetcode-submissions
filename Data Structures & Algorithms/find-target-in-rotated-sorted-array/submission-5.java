class Solution {
    public int search(int[] nums, int target) {
        int l=0,r=nums.length-1;

        while(l<r){
            int mid = l+(r-l)/2;
            if(nums[mid]>nums[r]){
                l = mid+1; 
            }else{
                r=mid;
            }
        }

        int pivot =l;
        if (pivot == 0) {
            return binarySearch(nums, target, 0, nums.length-1);
        }
        if(nums[0]<= target &&  target <= nums[pivot-1] ) {
            return binarySearch(nums,target,0,pivot-1);
        }
        else return binarySearch(nums,target,pivot,nums.length-1); 
    }

    public int binarySearch(int[] nums,int target,int left, int right){
        while(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid]==target){
                return mid;
            }else if(nums[mid]< target){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        return -1;
    }
}
