class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
             int [] diff = new int[1001];
            int passanger = 0;
            for(int i=0; i<trips.length;i++){
                int num = trips[i][0];
                int from = trips[i][1];
                int to = trips[i][2];
              diff[from] +=num;
              diff[to] -=num;
            }
               for(int location =0; location<=1000;location++){
                    
                     passanger += diff[location];
             if(passanger >capacity){
                    return false;
                }
            }
        
        return true;
    }
}