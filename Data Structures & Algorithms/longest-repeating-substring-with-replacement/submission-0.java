class Solution {
    public int characterReplacement(String s, int k) {
        int res=0;
        for(int i=0;i<s.length();i++){
            HashMap<Character, Integer> freqMap = new HashMap<>();
            int maxf = 0;
            for(int j=i;j<s.length();j++){
                freqMap.put(s.charAt(j),freqMap.getOrDefault(s.charAt(j),0)+1);
                maxf = Math.max(maxf, freqMap.get(s.charAt(j)));
                if((j-i+1)-maxf <= k){
                    res = Math.max(res,j-i+1);
                }
            }
        }

        return res;
        
    }
}
