class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int count = 0;
        int sum = 0;
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int i=0; i<nums1.length;i++)
{
     for(int j=0; j<nums2.length;j++){
         sum = nums1[i] + nums2[j];
         map.put(sum,map.getOrDefault(sum,0)+1);
     }

}  

for(int k=0; k<nums3.length;k++){
    for(int l=0; l<nums4.length;l++){
        sum = nums3[k]+nums4[l];
        int requiredSum = -sum;
       count += map.getOrDefault(requiredSum, 0);
       
    }
}
  return count;
  }
}