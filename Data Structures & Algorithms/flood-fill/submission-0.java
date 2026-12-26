class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int scolor = image[sr][sc];
        // No change 
        if(scolor == color) return image;

        int m = image.length;
        int n = image[0].length;

        dfs(image, sr, sc, m, n, scolor, color);

        return image;    
    }

    private void dfs(int[][] image, int cr, int cc, int m, int n, int scolor, int color){
        System.out.println("cr/cc "+ cr + " " + cc);
        // Exit condition: out of bounds or color not 
        if( cr < 0 || cc < 0 || cr >= m || cc >= n || image[cr][cc] != scolor)
            return;

        // Mark visited and changed
        image[cr][cc] = color;

        // Go further all directions
        // down
        dfs(image, cr+1, cc, m, n, scolor, color);
        // right
        dfs(image, cr, cc+1, m, n, scolor, color);
        // up
        dfs(image, cr-1, cc, m, n, scolor, color);
        // left
        dfs(image, cr, cc-1, m, n, scolor, color);
    }
}