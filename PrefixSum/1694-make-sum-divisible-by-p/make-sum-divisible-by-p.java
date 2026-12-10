class Solution {
    public int minSubarray(int[] nums, int p) {
        int n = nums.length;
        long totalsum = 0;
      for(int num:nums){
        totalsum += num;
      }
      int rem = (int)(totalsum%p);
      if(rem==0){
        return 0;
      }
       int minlen = n;
       HashMap<Integer,Integer> map = new HashMap<>(n+1);
       map.put(0,-1);
       long presum = 0;
      for(int i=0; i<nums.length;i++){
         presum += nums[i];
        int prerem = (int)(presum % p);
        int targetrem = (prerem - rem + p ) % p;
        if(map.containsKey(targetrem)){
            minlen = Math.min(minlen,i-map.get(targetrem));
        }
        map.put(prerem,i);
      }
       if (minlen == n) {
    return -1;
}

return minlen;
       
    }
}