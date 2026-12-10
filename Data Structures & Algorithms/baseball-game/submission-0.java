class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();
        for(String s: operations){
            switch (s){
                case "D" -> {
                    int val = stack.pop();
                    stack.push(val);
                    stack.push(val*2);
                }
                case "C" -> stack.pop();
                case "+" -> {
                    int val2 = stack.pop();
                    int val1 = stack.pop();
                    stack.push(val1);
                    stack.push(val2);
                    stack.push(val1+val2);
                }
                default -> stack.push(Integer.valueOf(s));
            }
        }
        int res = 0;
        while(!stack.isEmpty()){
            res+=stack.pop();
        }
        return res;
    }
}