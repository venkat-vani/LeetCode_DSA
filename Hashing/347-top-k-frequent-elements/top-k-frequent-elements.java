class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       
        HashMap<Integer,Integer>map  =new HashMap<>();
        for(int i=0; i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);

        }
        ArrayList<Integer> List = new ArrayList<>(map.keySet());
        List.sort((a,b) -> map.get(b) - map.get(a));
        
        int [] result = new int[k];
        for(int i=0; i<k; i++){
            result[i] = List.get(i);
        }
        return result;
    }
}