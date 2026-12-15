class myStack {
    Queue<Integer> q = new LinkedList<>();

    void push(int x) {
        
        if(q.isEmpty()) q.add(x);
        else{
           
            
            int size = q.size();
            
            q.add(x);
            
            for(int i = 1; i <= size; i++){
                q.add(q.remove());
            }
        }
    }

    void pop() {
        if(!q.isEmpty()) q.remove();
    }

    int top() {
        
        return q.isEmpty()? -1 : q.peek();
    }

    int size() {
        return q.size();
    }
}
