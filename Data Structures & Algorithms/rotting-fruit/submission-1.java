class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Deque<int[]> queue = new ArrayDeque<>();
        int freshCount = 0;
        int timer = 0;

        // Find the rotten starting point(s) and enqueue them
        for(int i =0; i < m; i++){
            for(int j = 0; j < n; j++){
                switch(grid[i][j]){
                    case 2 -> queue.add(new int[]{i,j});
                    case 1 -> freshCount++;
                }
            }
        }


        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
        while(!queue.isEmpty() && freshCount > 0){
            int qLength = queue.size();
            for(int i = 0; i < qLength; i++){
                int[] sq = queue.remove();
                int r= sq[0];
                int c= sq[1];
                for(int[] dir: dirs){
                    int dr = dir[0];
                    int dc = dir[1];

                    if(r+dr < 0 || c+dc < 0 || r+dr >= m || c+dc >= n || grid[r+dr][c+dc] != 1) continue;
                    grid[r+dr][c+dc] = 2; // transition to rotten
                    freshCount--;
                    queue.add(new int[]{r+dr,c+dc});              
                }
            }
            timer++;
        }

        return freshCount==0?timer:-1;
    }
}
