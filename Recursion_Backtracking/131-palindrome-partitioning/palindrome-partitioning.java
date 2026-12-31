class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>>result = new ArrayList<>();
        List<String>current = new ArrayList<>();
        generate(0,s,current,result);
        return result;
    }
    public void generate(int index,String s, List<String>current,List<List<String>>result){
         if(index==s.length()){
            
            result.add(new ArrayList<>(current));
            return;
         
         }
        for(int i=index; i<s.length();i++){
            String sub = s.substring(index,i+1);
            if(ispalindrom(sub)){
                current.add(sub);
                generate(i+1,s,current,result);
                current.remove(current.size()-1);
            }

        }

    }
    public boolean ispalindrom(String str){
        int s = 0;
        int e =str.length()-1;
        while(s<e){
            if(str.charAt(s)!=str.charAt(e)){
                return false;
            }
            s++;
            e--;
        }
        return true;
    }
}