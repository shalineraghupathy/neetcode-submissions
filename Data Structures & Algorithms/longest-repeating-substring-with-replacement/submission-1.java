class Solution {
    public int characterReplacement(String s, int k) {
        int res=0;
        // for(int i=0;i<s.length();i++){
        //     HashMap<Character, Integer> freqMap = new HashMap<>();
        //     int maxf = 0;
        //     for(int j=i;j<s.length();j++){
        //         freqMap.put(s.charAt(j),freqMap.getOrDefault(s.charAt(j),0)+1);
        //         maxf = Math.max(maxf, freqMap.get(s.charAt(j)));
        //         if((j-i+1)-maxf <= k){
        //             res = Math.max(res,j-i+1);
        //         }
        //     }
        // }
        HashSet<Character> charSet = new HashSet<>();
        for(char c:s.toCharArray()){
            charSet.add(c);
        }

        for(char c:charSet){
            int count=0, l=0;
            for(int r=0;r<s.length();r++){
                if(s.charAt(r)==c){
                    count++;
                }
                while((r-l+1)-count>k){
                    if(s.charAt(l)==c){
                        count--;
                    }
                    l++;
                }
                res=Math.max(res, r-l+1);
            }
        }

        return res;
        
    }
}
