class Solution {
    public void solve(char[][] board) {
        if (board == null || board.length == 0) return;
        
        int nr = board.length;
        int nc = board[0].length;

        // 1. Traverse left and right borders
        for (int i = 0; i < nr; i++) {
            if (board[i][0] == 'O') {
                dfs(board, i, 0, nr, nc);
            }
            if (board[i][nc - 1] == 'O') {
                dfs(board, i, nc - 1, nr, nc);
            }
        }

        // 2. Traverse top and bottom borders (ensure this is included!)
        for (int j = 0; j < nc; j++) {
            if (board[0][j] == 'O') {
                dfs(board, 0, j, nr, nc);
            }
            if (board[nr - 1][j] == 'O') {
                dfs(board, nr - 1, j, nr, nc);
            }
        }

        // 3. Flip captured 'O's to 'X' and restore 'V's back to 'O'
        for (int i = 0; i < nr; i++) {
            for (int j = 0; j < nc; j++) {
                if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
                if (board[i][j] == 'V') {
                    board[i][j] = 'O';
                }
            }
        }
    }

    // Remaining part: DFS helper to mark safe 'O's as 'V'
    private void dfs(char[][] board, int r, int c, int nr, int nc) {
        // Base case: out of bounds or not an unvisited 'O'
        if (r < 0 || r >= nr || c < 0 || c >= nc || board[r][c] != 'O') {
            return;
        }

        // Mark as visited / safe from capture
        board[r][c] = 'V';

        // Explore all 4 adjacent directions
        dfs(board, r + 1, c, nr, nc); // Down
        dfs(board, r - 1, c, nr, nc); // Up
        dfs(board, r, c + 1, nr, nc); // Right
        dfs(board, r, c - 1, nr, nc); // Left
    }
}