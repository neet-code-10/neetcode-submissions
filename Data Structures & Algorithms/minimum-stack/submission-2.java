class MinStack {

    final Deque<Integer> stack;
    final Deque<Integer> mins;

    public MinStack() {
        stack = new ArrayDeque<>();
        mins = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if(mins.isEmpty()){
            mins.push(val);
        } else {
            int min = Math.min(val,mins.peek());
            mins.push( min );
        }
    }
    
    public void pop() {
        stack.pop();
        mins.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return mins.peek();
    }
}
