class Solution {
    private static final Map<Character,Character> parens = new HashMap<>();
    static{
        parens.put(']','[');
        parens.put('}','{');
        parens.put(')','(');
    }
    public boolean isValid(String s) {

        Deque<Character> stack = new ArrayDeque<>();

        if(parens.keySet().contains(s.charAt(0))) return false;
        for(int i  = 0; i < s.length(); i++){
            char c = s.charAt(i);
            // Closing
            if(parens.keySet().contains(c)){
                // no matching opening
                if(parens.get(c) != stack.peek()){
                    return false;
                }
                stack.pop();
            } else {
               stack.push(c);
            }
        }
        return stack.isEmpty();
    }
}
