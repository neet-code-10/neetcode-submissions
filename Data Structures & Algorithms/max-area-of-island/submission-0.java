class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int maxArea = 0;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    int area = dfs(grid, i, j, m, n);
                    maxArea = Math.max(area, maxArea);
                }
            }
        }

        return maxArea;
    }

    private int dfs(int[][] grid, int row, int col, int m, int n){
        if(row < 0 || col < 0 || row >= m || col >= n || grid[row][col] == 0)
            return 0;
        
        grid[row][col] = 0;
        int count = 1;

        count += dfs(grid, row+1, col, m, n);
        count += dfs(grid, row, col+1, m, n);
        count += dfs(grid, row-1, col, m, n);
        count += dfs(grid, row, col-1, m, n);

        return count;
    }
}
