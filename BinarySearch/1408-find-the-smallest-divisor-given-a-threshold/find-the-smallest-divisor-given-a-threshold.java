class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int  e = 0;
        for(int num:nums){
             e = Math.max(e,num);
        }
        int s  = 1;
        int ans = e;
       // int sum = 0;
        while(s<=e){
            int mid = s + (e-s)/2;
            int totalthershold = 0;
            for(int num:nums){
          int sum = (num+mid-1)/mid;
                totalthershold += sum;
        }
        if(totalthershold<=threshold){
            ans = mid;
            e = mid -1;
        }
        
        else{
            s = mid+1;
        }
        }

        return ans;
    }
}