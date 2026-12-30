// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         StringBuilder sb = new StringBuilder();
//         int max = 0;
//         int count=0;

//         for(int i=0;i<s.length();i++){
//             char c= s.charAt(i);
//             int index = sb.indexOf(String.valueOf(c));
//             if(index<0){
//                 sb.append(c);
//                 count++;    
//             }else{
//                 sb.delete(0,sb.length());
//                 sb.append(c);
//             }
//             max= Math.max(max,sb.length());
//         }

//         return max;
        
//     }
// }
class Solution {
    public int lengthOfLongestSubstring(String s) {
        StringBuilder sb = new StringBuilder();
        int max = 0;

        for(int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);
            int index = sb.indexOf(String.valueOf(c));

            if(index < 0) {
                sb.append(c);
            } else {
                sb.delete(0, index + 1);
                sb.append(c);
            }

            max = Math.max(max, sb.length());
        }

        return max;
    }
}
