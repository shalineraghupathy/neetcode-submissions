class Solution {
    public int[] twoSum(int[] numbers, int target) {
        if(numbers.length<=0) return new int[]{};
        int l=0, r=numbers.length-1;
        while(l<r){
            if(numbers[l]+numbers[r]==target){
                return new int[]{numbers[l],numbers[r]};
            }
            else if (numbers[l]+numbers[r] > target){
                r--;
            }else{
                l++;
            }

        }
        return new int[]{};
    }
}
