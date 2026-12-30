class Solution {
    public int search(int[] nums, int target) {
        
        return binarySearch(nums,target,0);
   
    }

    public int binarySearch(int[] nums, int target,int offset){
        if (nums.length == 0) return -1;
        int mid = Math.abs(nums.length/2);
        if (nums[mid] == target) return offset+mid;
        else if (nums[mid]< target) {
            return binarySearch(Arrays.copyOfRange(nums,mid+1,nums.length),target,offset+mid+1);
        }
        else{
            return binarySearch(Arrays.copyOfRange(nums,0,mid),target,offset);
        }
    }
}
