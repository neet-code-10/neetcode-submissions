class Solution:
    def isValid(self, s: str) -> bool:
        parenthesis = {
            '}':'{', 
            ')':'(', 
            ']':'['
            }
        stack = [];
        for c in s:
            if c in parenthesis: 
                if not stack or stack[-1] != parenthesis[c]:
                    return False
                else:
                    stack.pop()
            else:
                stack.append(c)
        return not bool(stack)

                