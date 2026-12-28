class Solution {
    public int rob(int[] nums) {
        int[] maxNums = new int[nums.length];

        if(nums.length == 1){
            return nums[0];
        }
        if(nums.length == 2){
           return Math.max(nums[0], nums[1]);
        }

        maxNums[0] = nums[0];
        maxNums[1] = Math.max(maxNums[0], nums[1]);
        
        return dfs(nums.length-1, nums, maxNums);
    }

    int dfs(int n, int[] nums, int[] cache){
        if(n >= cache.length || n < 0){
            return 0;
        }
        if(cache[n] == 0){
            cache[n] = Math.max( dfs(n-1, nums, cache), dfs(n-2, nums, cache) + nums[n]);
        }
        return cache[n];

    }
}
