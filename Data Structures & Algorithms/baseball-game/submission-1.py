class Solution:
    def calPoints(self, operations: List[str]) -> int:
        stack = []
        for s in operations:
            if s == "C":
                stack.pop()
            elif s == "D":
                stack.append(2*stack[-1])
            elif s == "+":
                val1 = stack.pop()
                sum_val = val1+stack[-1]
                stack.append(val1)
                stack.append(sum_val)
            else:
                stack.append(int(s))
        return sum(stack)

        

