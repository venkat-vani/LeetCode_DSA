class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int n= arr.length;
        int q = queries.length;
        int [] ans = new int[q];
         int[] prefix = new int[n + 1];
        for(int i=0; i<n; i++){
            prefix[i+1] = prefix[i]^arr[i];

        }
        for(int i=0;i<q;i++){
            int left = queries[i][0];
            int right = queries[i][1];
            ans[i] = prefix[right+1]^prefix[left];

        }
        return ans;
    }
}