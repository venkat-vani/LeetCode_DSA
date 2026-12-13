class Solution {
    public long gridGame(int[][] grid) {
        int n = grid[0].length;
        long topsum = 0;
        long bottomsum = 0;
        for(int i=0; i<n;i++){
            topsum += grid[0][i];
        }
         long answer = Long.MAX_VALUE;
        for(int j=0; j<n; j++){
            topsum -= grid[0][j];
            long robot2score = Math.max(topsum,bottomsum);
        answer = Math.min(answer,robot2score);
        bottomsum += grid[1][j];
        }

        return answer;
    }
}