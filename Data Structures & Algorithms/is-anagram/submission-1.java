class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length()==t.length()){
            // char[] sArr = s.toCharArray();
            // char[] tArr = t.toCharArray();

            // Arrays.sort(sArr);
            // Arrays.sort(tArr);

            // return Arrays.equals(sArr,tArr);

            HashMap<Character, Integer> sMap = new HashMap<>();
            HashMap<Character, Integer> tMap = new HashMap<>();

            for(int i=0;i<s.length();i++){
                sMap.put(s.charAt(i),sMap.getOrDefault(s.charAt(i),0) +1);
                tMap.put(t.charAt(i),tMap.getOrDefault(t.charAt(i),0) +1);
            }

            return sMap.equals(tMap);

        }

        return false;
    }
}
