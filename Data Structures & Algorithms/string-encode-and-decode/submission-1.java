class Solution {

    public String encode(List<String> strs) {
        if(strs.size()>0){
        StringBuilder res = new StringBuilder();
        for(String str:strs){
            res.append(str + '>');
        }

        return res.toString();
        }
        return "";
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        String build = "";
        for(char c: str.toCharArray()){

            if (c!='>'){
                build+=c;
            }else{
                res.add(build);
                build="";
            }

        }

        return res;

        




    }
}
