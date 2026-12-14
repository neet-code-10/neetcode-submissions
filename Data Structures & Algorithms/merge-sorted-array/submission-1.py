class Solution:
    def merge(self, nums1: List[int], m: int, nums2: List[int], n: int) -> None:
        """
        Do not return anything, modify nums1 in-place instead.
        """
        ins = m+n-1
        cur1 = m-1
        cur2 = n-1
        
        while cur2 >= 0:
            if cur1 >= 0 and nums1[cur1] > nums2[cur2]:
                nums1[ins] = nums1[cur1]
                ins -=1
                cur1 -=1
            else:
                nums1[ins] = nums2[cur2]
                ins -=1
                cur2 -=1
            