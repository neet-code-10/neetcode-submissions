class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        if(grid[0][0] == 1) 
            return -1;
 
        int n = grid.length;

        Deque<int[]> queue = new ArrayDeque<>();
        int[][] visited = new int[n][n];

        // Prime the queue
        queue.add(new int[]{0,0});
        visited[0][0] = 1;
        int length = 1;

        while(!queue.isEmpty()){
            int queueLength = queue.size();
System.out.println(queueLength +" "+ length);
            for(int i = 0 ; i<queueLength; i++){
                int[] square = queue.poll();
                int row = square[0];
                int col = square [1];
                if(row == n-1 && col == n-1)
                    return length;

                int[][] neighbours = {
                    {row+1, col},
                    {row+1, col+1},{row, col+1},{row-1, col+1},
                    {row-1, col},{row-1, col-1},{row, col-1},
                    {row-1, col-1}
                };
                for(int[] cand:neighbours){
                    if(cand[0]<0 || cand[1] < 0 || cand[0] >= n || cand[1] >=n 
                    || visited[cand[0]][cand[1]] == 1 || grid[cand[0]][cand[1]] == 1)
                        continue;
                    queue.add(cand);
                    visited[cand[0]][cand[1]] = 1;
                }
            }
            length++;
        }



        return -1;
    }
}