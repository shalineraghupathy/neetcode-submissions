class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Map<Integer, Integer> countMap = new HashMap<>();
        for(int num:nums){
            countMap.put(num, countMap.getOrDefault(num,0)+1);
        }
        List<List<Integer>> res = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            countMap.put(nums[i],countMap.get(nums[i])-1);
            if(i>0&& nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<nums.length;j++){
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                countMap.put(nums[j],countMap.get(nums[j])-1);
                    int target = -(nums[i]+nums[j]);
                    if(countMap.getOrDefault(target,0)>0){
                        res.add(Arrays.asList(nums[i],nums[j],target));
                    }
                
                
            }
            for(int j=i+1;j<nums.length;j++){
                countMap.put(nums[j],countMap.get(nums[j])+1);
            }
        }
            
            return res;
         }    
}

