class Solution {
    public int maxScore(String s) {
      
        int n = s.length();
        int ans = 0;
        int leftsum = 0;
        int rightsum = 0;
       for(int i=0; i<n;i++){
           if(s.charAt(i)=='1'){
            rightsum++;
           }
       }
            for(int i=0; i<n-1;i++){
                if(s.charAt(i)=='0'){
                    leftsum++;
                }
                else{
                    rightsum--;
                }
                int totalsum = leftsum+rightsum;
            ans = Math.max(ans,totalsum);
            }
         return ans;   
    }
}