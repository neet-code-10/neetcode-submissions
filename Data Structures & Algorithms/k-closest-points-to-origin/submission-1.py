class Point:
    def __init__(self, x, y):
        self.x = x
        self.y = y
    def __lt__(self, other):
        return (self.x ** 2 + self.y **2 ) ** 0.5 < (other.x ** 2 + other.y **2 ) ** 0.5

class Solution:
    def kClosest(self, points: List[List[int]], k: int) -> List[List[int]]:
        maxHeap = [];
        for point in points:
            x = point[0]
            y = point[1]
            heapq.heappush_max(maxHeap, (x**2+y**2, point))
            if len(maxHeap)>k:
                heapq.heappop_max(maxHeap)
        return [t[1] for t in maxHeap]
        
        
        
