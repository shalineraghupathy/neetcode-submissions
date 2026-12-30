class Solution {
    public int lengthOfLongestSubstring(String s) {
        // StringBuilder sb = new StringBuilder();
        // int max = 0;

        // for(int i=0;i<s.length();i++){
        //     char c= s.charAt(i);
        //     int index = sb.indexOf(String.valueOf(c));
        //     if(index<0){
        //         sb.append(c); 
        //     }else{
        //         sb.delete(0,index+1);
        //         sb.append(c);
        //     }
        //     max= Math.max(max,sb.length());
        // }

        // return max;
        HashMap<Character, Integer> map = new HashMap<>();
        int l=0,res=0;
        for(int r=0;r<s.length();r++){
            if(map.containsKey(s.charAt(r))){
                l=Math.max(map.get(s.charAt(r))+1,l);
            }
            map.put(s.charAt(r),r);
            res= Math.max(res,r-l+1);
        }
        return res;
    }
}
