class Solution:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        low, high = 1, max(piles)
        res = high

        while low <= high:
            rate = (low+high)//2
            time = 0;
            for p in piles:
                time += math.ceil(p/rate)
            if time <= h:
                res = rate
                high = rate-1
            else:
                low = rate+1
        return res
