class MyQueue {

    private ArrayDeque<Integer> stk = new ArrayDeque<>();

    public MyQueue() {
        
    }
    
    public void push(int x) {
        int s = stk.size();
        ArrayDeque<Integer> temp = new ArrayDeque<>();

        while (!stk.isEmpty()) {
            temp.push(stk.pop());
        }

        stk.push(x);

        while (!temp.isEmpty()) {
            stk.push(temp.pop());
        }
        
    }
    
    public int pop() {
        return stk.pop();
    }
    
    public int peek() {
        return stk.peek();
    }
    
    public boolean empty() {
        return stk.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna