class Solution {
    public int numIslands(char[][] grid) {
        int nr = grid.length;
        int nc = grid[0].length;
        int cnt = 0;
        for(int i = 0; i < nr; i++){
            for(int j = 0; j < nc; j++){
                if(grid[i][j] == '1'){
                    cnt++;
                    dfs(grid, i, j, nr, nc);
                }
            }
        }
        return cnt;
    }
    public void dfs(char[][] grid, int i, int j, int nr, int nc){
        if(i < 0 || i > (nr - 1) || j < 0 || j > (nc - 1) || grid[i][j] != '1'){
            return;
        }
        grid[i][j] = 'V';
        dfs(grid, i, j + 1, nr, nc);
        dfs(grid, i + 1, j, nr, nc);
        dfs(grid, i, j - 1, nr, nc);
        dfs(grid, i - 1, j, nr, nc);
    }
}