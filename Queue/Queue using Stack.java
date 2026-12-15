class myQueue {
    
    Stack<Integer> st = new Stack<>();
    
    void enqueue(int x) {
        
        if(st.isEmpty()) st.push(x);
        else{
            
            Stack<Integer> aux = new Stack<>();
            
            while(!st.isEmpty()) aux.push(st.pop());
            
            st.push(x);
            
            while(!aux.isEmpty()) st.push(aux.pop());
        }
    }

    void dequeue() {
        
        if(!st.isEmpty()) st.pop();
    }

    int front() {
        
        return st.isEmpty()? -1:st.peek();
    }

    int size() {
        return st.size();
    }
}
