class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer> res = new ArrayList<>();

        Map<Integer, Integer> map = new HashMap<>();
        for(int num:nums){
                map.put(num,map.getOrDefault(num,0)+1);
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue()>=k){
                res.add(entry.getKey());
            }
        }

        return res.stream().mapToInt(i -> i).toArray();

    }
}
