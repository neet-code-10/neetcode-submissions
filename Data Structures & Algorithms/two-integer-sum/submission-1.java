class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> m = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            m.put(nums[i], i);
        }
        for(int i = 0; i < nums.length; i++){
            int num = nums[i];
            int comp = target - num;
            if(m.containsKey(comp)&& m.get(comp) !=i){
                return new int[]{i, m.get(comp)};
            }
        }
        return null;
    }
}
