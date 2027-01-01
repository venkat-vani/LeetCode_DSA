class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        HashSet<String>set = new HashSet<>(wordDict);
        HashMap<Integer,Boolean>memo = new HashMap<>();
        return generate(0,s,set,memo);
        
    }
    public boolean generate(int index,String s,HashSet<String>set,HashMap<Integer,Boolean>memo){
        if(index==s.length()){
            return true;
        }
        if(memo.containsKey(index)){
             return memo.get(index);
        }
        for(int i=index; i<s.length();i++){
            String word = s.substring(index,i+1);
            if(set.contains(word)){
                   if (generate(i + 1, s, set, memo)) {

                memo.put(index,true);
                return true;
            }
            }
        }
        memo.put(index,false);
        return false;
    }
}