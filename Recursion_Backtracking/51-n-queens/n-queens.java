class Solution {

    public List<List<String>> solveNQueens(int n) {

        char[][] board = new char[n][n];

        // Initialise the board with '.'
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        List<List<String>> res = new ArrayList<>();

        dfs(0, board, n, res);

        return res;
    }

    public void dfs(int row, char[][] board, int n,
                    List<List<String>> res) {

        // Base case: all queens are placed
        if (row == n) {

            List<String> currentBoard = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                currentBoard.add(new String(board[i]));
            }

            res.add(currentBoard);
            return;
        }

        // Try every column in the current row
        for (int col = 0; col < n; col++) {

            if (isSafe(board, row, col, n)) {

                // Choose
                board[row][col] = 'Q';

                // Explore
                dfs(row + 1, board, n, res);

                // Undo
                board[row][col] = '.';
            }
        }
    }

    public boolean isSafe(char[][] board, int row,
                          int col, int n) {

        // Check same column
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Check upper-left diagonal
        int i = row - 1;
        int j = col - 1;

        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') {
                return false;
            }

            i--;
            j--;
        }

        // Check upper-right diagonal
        i = row - 1;
        j = col + 1;

        while (i >= 0 && j < n) {
            if (board[i][j] == 'Q') {
                return false;
            }

            i--;
            j++;
        }

        return true;
    }
}