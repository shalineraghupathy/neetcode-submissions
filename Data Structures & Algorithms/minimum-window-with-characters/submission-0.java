class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty() )return "";

        Map<Character, Integer> need = new HashMap<>();
        for(char c: t.toCharArray()){
            need.put(c, need.getOrDefault(c,0)+1);
        }
        int[] res={-1,-1};
        int resL = Integer.MAX_VALUE;

        for(int i=0;i<s.length();i++){
            Map<Character, Integer> have = new HashMap<>();
            for(int j=i;j<s.length();j++){
                have.put(s.charAt(j),have.getOrDefault(s.charAt(j),0)+1);
                boolean flag = true;
                for(char c:need.keySet()){
                    if(have.getOrDefault(c,0)<need.get(c)){
                        flag = false;
                        break;
                    }
                }
                if(flag&& (j-i+1)<resL){
                    resL = j-i+1;
                    res[0]=i;
                    res[1] = j;
                }
            }
        }
        return resL == Integer.MAX_VALUE? "": s.substring(res[0],res[1]+1);
    }
}
