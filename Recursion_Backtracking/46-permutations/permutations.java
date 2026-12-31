class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>>result = new ArrayList<>();
        List<Integer>current = new ArrayList<>();
        boolean [] freq = new boolean[nums.length];
        permutation(nums,freq,current,result);
        return result;
    }
    public void permutation(int [] nums,boolean [] freq, List<Integer>current,List<List<Integer>>result){
      if(current.size()==nums.length){
        result.add(new ArrayList<>(current));
        return;
      }
      for(int i=0;i<nums.length;i++){
      if(freq[i]){
      continue;
      }
      current.add(nums[i]);
        freq[i] = true;
        
        permutation(nums,freq,current,result);
         current.remove(current.size()-1);
        freq[i] = false;
       
      }
      


    }
}