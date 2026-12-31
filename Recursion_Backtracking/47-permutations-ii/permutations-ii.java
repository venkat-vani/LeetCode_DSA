class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
     List<List<Integer>>result = new ArrayList<>();
     List<Integer>current = new ArrayList<>();
     Set<List<Integer>> set = new HashSet<>();
     boolean [] freq = new boolean[nums.length];
     generate(freq,nums,current,set);
     result.addAll(set);
     return result;    
    
    }
    public void generate( boolean [] freq,int[] nums,List<Integer>current, Set<List<Integer>> set){
        
        if(current.size()==nums.length){
            set.add(new ArrayList<>(current));
        
        return;
        }
        for(int i=0; i<nums.length;i++){
            if(freq[i]){
                continue;
            }
            current.add(nums[i]);
            freq[i] = true;
            generate(freq,nums,current,set);
            current.remove(current.size()-1);
            freq[i] = false;
        }
    }
}