class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()) return false;

        Map<Character, Integer> s1map = new HashMap<>();
        for(char c: s1.toCharArray()){
            s1map.put(c, s1map.getOrDefault(c,0)+1);
        }
        int need = s1map.size();
        
        for(int i=0;i<s2.length();i++){
            Map<Character, Integer> s2map = new HashMap<>();
            int cur = 0;
            for(int j=i;j<s2.length();j++){
                char c=s2.charAt(j);
                s2map.put(c, s2map.getOrDefault(c,0)+1);
                if(s1map.getOrDefault(c,0)<s2map.get(c)) break;
                if(s1map.getOrDefault(c,0)==s2map.get(c)) cur++;
                if(cur==need) return true;
            }
        }

        return false;


        
    }
}
