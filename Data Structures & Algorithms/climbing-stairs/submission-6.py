class Solution:
    def __init__(self):
        self.cost = {}
    def climbStairs(self, n: int) -> int:
        if n==1:
            self.cost[1]=1
            return 1;
        elif n==2:
            self.cost[2]=2
            return 2;
        else:
            print("looking for ", n)
            if n not in self.cost:
                self.cost[n]=self.climbStairs(n-1) + self.climbStairs(n-2)
            return self.cost[n]