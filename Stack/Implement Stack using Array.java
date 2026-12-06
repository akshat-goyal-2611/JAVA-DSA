class myStack {
    
    int[] arr;
    int i;
    int cap;
    public myStack(int n) {
        
        arr = new int[n];
        i = -1;
        cap = n;
    }

    public boolean isEmpty() {
        
        return (i == -1);
    }

    public boolean isFull() {
       
       return (i == cap-1);
    }

    public void push(int x) {
       
        if(i != cap-1){
            arr[i+1] = x;
            i++;
        } 
    }

    public void pop() {
        if(i != -1){
            i = i-1;
        }
    }

    public int peek() {
        
        if(i != -1) return arr[i];
        return -1;
    }
}
