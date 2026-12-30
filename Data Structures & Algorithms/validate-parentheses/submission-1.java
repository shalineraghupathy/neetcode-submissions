class Solution {
    public boolean isValid(String s) {

        // while(s.contains("()")||s.contains("{}")||s.contains("[]")){
        //     s=s.replace("()","");
        //     s=s.replace("{}","");
        //     s=s.replace("[]","");
        // }
        // return s.isEmpty();

        Stack<Character> stack = new Stack<>();
        HashMap<Character,Character> map = new HashMap<>();
        map.put(')','(');
        map.put(']','[');
        map.put('}','{');

        for(char c:s.toCharArray()){
            if(map.containsKey(c)){
                if(!stack.isEmpty() && stack.peek()==map.get(c)){
                    stack.pop();
                }else{
                    return false;
                }
            }else{
                stack.push(c);
            }
        }

        return stack.isEmpty();
        
    }
}
