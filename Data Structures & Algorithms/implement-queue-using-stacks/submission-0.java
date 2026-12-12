class MyQueue {
    Deque<Integer> input;
    Deque<Integer> output;
    public MyQueue() {
        this.input = new ArrayDeque<>();
        this.output = new ArrayDeque<>();
    }
    
    public void push(int x) {
        input.push(x);
    }
    
    public int pop() {
        if (this.output.isEmpty()) {
            move();
        }
        return this.output.pop();
    }
    
    public int peek() {
        if (this.output.isEmpty()) {
            move();
        }
        return this.output.peek();
    }
    
    public boolean empty() {
        if (this.output.isEmpty() && this.input.isEmpty()) return true;
        return false;
    }

    private void move() {
        while (!this.input.isEmpty()) {
            int val = this.input.pop();
            this.output.push(val);
        }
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