class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer>set = new HashSet<>();
      for(int num:nums){
        set.add(num);
      }
     int maxlen = 0;
      for(int num:set){
        if(!set.contains(num-1)){
            int currentnum = num;
            int length = 1;

            while(set.contains(currentnum+1)){
                length++;
                currentnum++;
            }

            maxlen = Math.max(maxlen,length);
        }
      }
      return maxlen;
    }
}