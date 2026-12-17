class MinStack {

    Stack<Integer> s;
    Stack<Integer> minSt;

    public MinStack() {
        s = new Stack<>();
        minSt = new Stack<>();
    }
    
    public void push(int value) {
        s.push(value);
        
        if(minSt.isEmpty() || value <= minSt.peek()){
            minSt.push(value);
        }
    }
    
    public void pop() {

        if(s.peek().equals(minSt.peek())) {
            minSt.pop();
        }
        
        s.pop();

    }
    
    public int top() {
        return s.peek(); 
    }
    
    public int getMin() {
        return minSt.peek();
    }
}