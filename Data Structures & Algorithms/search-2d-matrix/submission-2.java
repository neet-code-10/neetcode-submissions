class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int low = 0, high=matrix.length*matrix[0].length-1;
System.out.println("m "+matrix[0].length);        
System.out.println("n "+matrix.length);        

        while(low <= high){
            int mid = (low+high)/2;
            int cand = findValue(mid, matrix);
            if(cand < target){
                low = mid+1;
            } else if(cand > target){
                high = mid-1;
            } else {
                return true;
            }
        }
        return false;
    }

    private int findValue(int position, int[][] matrix){
        int row = position / matrix[0].length;
        int col = position % matrix[0].length;

        return matrix[row][col];
    }
}
