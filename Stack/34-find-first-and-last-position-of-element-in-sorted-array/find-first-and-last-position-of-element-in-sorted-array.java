class Solution {
    public static int[] searchRange(int[] nums,int target){
        int first  = firstpos(nums,target);
        int last = lastpos(nums,target);

        return new int[]{first,last};
    }
    public static int firstpos(int []nums,int target){
        int start = 0;
        int end = nums.length-1;
        int first  = -1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(nums[mid]==target){
              first = mid;
                end = mid-1;
            }
         else if(nums[mid]>target){
            end = mid-1;
         }
         else{
            start = mid+1;
         }
        }
        return first;
    }
    public static int lastpos(int []nums,int target){
        int start = 0;
        int end = nums.length-1;
        int last  = -1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(nums[mid]==target){
              last = mid;
                start = mid+1;
            }
         else if(nums[mid]>target){
            end = mid-1;
         }
         else{
            start = mid+1;
         }
        }
        return last;
    }
}