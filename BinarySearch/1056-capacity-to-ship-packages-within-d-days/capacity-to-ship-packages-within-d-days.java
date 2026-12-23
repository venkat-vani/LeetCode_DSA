class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int sum = 0;
int max = Integer.MIN_VALUE; // We'll correct this below
        for(int weight: weights){
            sum += weight;
             max  = Math.max(weight,max);
        }
        int s = max;
        int e = sum;
        int ans = 0;
        while(s<=e){
            int mid = s + (e-s)/2;
            if(ispossible(weights,days,mid)){
                ans = mid;
                e = mid-1;
            }
            else{
                s = mid+1;
            }
            
        }
               return ans;
    }
    public boolean ispossible(int [] weights, int days, int capacity){
        
        int countdays = 1;
        int weightcount = 0;
        for(int i=0; i<weights.length;i++){
           if(weightcount + weights[i]<=capacity){
                weightcount+=weights[i];
           }
           else{
              countdays++;
              weightcount = weights[i];
              if(countdays>days){
                return false;
              }
           }
           
        }
        return true;
    }
}