class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> s = new HashSet<>(Arrays.stream(nums).boxed().toList());
        return s.size() != nums.length;
    }
}