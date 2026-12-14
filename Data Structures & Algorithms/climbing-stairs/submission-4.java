class Solution {
    int[] costs = new int[46];
    public int climbStairs(int n) {
        if(n==1){
            return 1;
        } else if (n==2){
            return 2;
        } else {
            if(costs[n]==0){
                int costn = climbStairs(n-1) + climbStairs(n-2);
                costs[n] = costn; 
            }
            return costs[n];
        }
    }
}
