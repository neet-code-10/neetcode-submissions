class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        mydict = {}
        for i in range(len(nums)):
            mydict[nums[i]] = i;
        for i in range(len(nums)):
            comp = target - nums[i]
            if comp in mydict and mydict[comp] > i:
                return [i, mydict[comp]]
        return None
        