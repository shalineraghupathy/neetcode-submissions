class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> res = new HashMap<>();

        for(String str:strs){
            char[] charArr = str.toCharArray();
            Arrays.sort(charArr);
            String sorted = new String(charArr);
            if(res.containsKey(sorted)){
                res.get(sorted).add(str);
            }else{
                res.put(sorted,new ArrayList<>());
                res.get(sorted).add(str);
            }
        }
        return new ArrayList<>(res.values());
        
    }
}
