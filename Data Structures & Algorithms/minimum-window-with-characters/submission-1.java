class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty() )return "";

        Map<Character, Integer> countT = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for(char c: t.toCharArray()){
            countT.put(c, countT.getOrDefault(c,0)+1);
        }
        int[] res={-1,-1};
        int resLen = Integer.MAX_VALUE;
        int have=0, need=countT.size(), l=0;

        for(int r=0;r<s.length();r++){
            char c= s.charAt(r);
            if(countT.containsKey(c)){
                window.put(c,window.getOrDefault(c,0)+1);
                if(window.get(c).equals(countT.get(c))){
                    have++;
                }
            }
            while(need==have){
                if((r-l+1)<resLen){
                    resLen = r-l+1;
                    res[0]=l;
                    res[1]=r;
                }
                char leftChar = s.charAt(l);
                if(countT.containsKey(leftChar)){
                    window.put(leftChar, window.get(leftChar)-1);
                    if(window.get(leftChar)<countT.get(leftChar)){
                        have--;
                    }
                }
                l++;
            }
        }

        // for(int i=0;i<s.length();i++){
        //     Map<Character, Integer> have = new HashMap<>();
        //     for(int j=i;j<s.length();j++){
        //         have.put(s.charAt(j),have.getOrDefault(s.charAt(j),0)+1);
        //         boolean flag = true;
        //         for(char c:need.keySet()){
        //             if(have.getOrDefault(c,0)<need.get(c)){
        //                 flag = false;
        //                 break;
        //             }
        //         }
        //         if(flag&& (j-i+1)<resL){
        //             resL = j-i+1;
        //             res[0]=i;
        //             res[1] = j;
        //         }
        //     }
        // }
        return resLen == Integer.MAX_VALUE? "": s.substring(res[0],res[1]+1);
    }
}
