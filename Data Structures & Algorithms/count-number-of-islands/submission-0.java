class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++)  {
                if(grid[i][j] == '1'){
                    count++;
                    dfs(grid, i, j, m, n);
                }
            }
        }
        return count;
    }

    void dfs(char[][] grid, int cr, int cc, int m , int n){
        if(cr < 0 || cc < 0 || cr >= m || cc >= n || grid[cr][cc] == '0') {
            return;
        }
        grid[cr][cc] = '0';
        dfs(grid, cr+1, cc, m, n);
        dfs(grid, cr, cc+1, m, n);
        dfs(grid, cr-1, cc, m, n);
        dfs(grid, cr, cc-1, m, n);
    }
}
