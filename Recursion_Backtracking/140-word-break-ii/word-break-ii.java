class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String>curr = new ArrayList<>();
       List<String>res = new ArrayList<>();
        HashSet<String>set = new HashSet<>(wordDict);
        generate(0,s,set,curr,res);
        return res;
    }
    public void generate(int index,String s,HashSet<String>set,List<String> curr,List<String>res){
        if(index==s.length()){
            res.add(String.join(" ",curr));
            return;
        }
        for(int i=index;i<s.length();i++){
            String word = s.substring(index,i+1);
            if(set.contains(word)){
               curr.add(word);
               generate(i+1,s,set,curr,res);
               curr.remove(curr.size()-1);
            }
        }
    }
}