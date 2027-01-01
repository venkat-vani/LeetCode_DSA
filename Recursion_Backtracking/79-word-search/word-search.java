class Solution {
    public boolean exist(char[][] board, String word) {
         int n = board.length;
         int m = board[0].length;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(dfs(word,board,i,j,0)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean dfs(String word,char[][] board,int row, int col,int index){
        if(index == word.length()){
            return true;
        }
        if (row < 0 || col < 0 ||
            row >= board.length ||
            col >= board[0].length ||
            board[row][col] == '#' ||
            board[row][col] != word.charAt(index)) {
            return false;
        }

        char temp = board[row][col];

        // Mark as visited
        board[row][col] = '#';

        boolean found = dfs(word,board,row+1,col,index+1) || 
         dfs(word,board,row-1,col,index+1) ||
          dfs(word,board,row,col+1,index+1) || 
           dfs(word,board,row,col-1,index+1);

           board[row][col] = temp;
           return found;
    }
}