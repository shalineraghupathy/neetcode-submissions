class Solution {

    public String encode(List<String> strs) {
        if(strs.size()>0){
        StringBuilder res = new StringBuilder();
        List<Integer> sizes = new ArrayList<>();
        for(String str:strs){
            sizes.add(str.length());
        }
        for(int size:sizes){
            res.append(size).append(',');
        }
        res.append('#');
        for(String str:strs){
            res.append(str);
        }

        return res.toString();
        }
        return "";
    }

    public List<String> decode(String str) {
        if(str.length()!=0){
        List<String> res = new ArrayList<>();
        List<Integer> sizes = new ArrayList<>();

        int i=0;
        while(str.charAt(i)!= '#'){
            StringBuilder s = new StringBuilder();
            while(str.charAt(i)!= ','){
                s.append(str.charAt(i));
                i++;
            }
            sizes.add(Integer.parseInt(s.toString()));
            i++;
        }
        i++;
        for(int size:sizes){
            res.add(str.substring(i,i+size));
            i+=size;
        }
        return res;
        
        }
        return new ArrayList<>();
    }
}
