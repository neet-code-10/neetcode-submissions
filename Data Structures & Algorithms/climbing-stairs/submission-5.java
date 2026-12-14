class Solution {
    public int climbStairs(int n) {

        if(n==1){
            return 1;
        } else if (n==2){
            return 2;
        } else {
            // Iterative
            int prev2 = 1;
            int prev1 = 2;

            int cur = 0;
            for(int i = 3; i <= n; i++){
                cur = prev2+prev1;
                prev2 = prev1;
                prev1 = cur;
            }
            return cur;
        }
    }
}
