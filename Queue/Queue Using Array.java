class myQueue {

    int[] arr;
    int front = 0, rear = -1;
    int size = 0;
    
    public myQueue(int n) {
        arr = new int[n];
    }

    public boolean isEmpty() {
        return size==0;
    }

    public boolean isFull() {
        return size==arr.length;
    }

    public void enqueue(int x) {
        
        if(!isFull()){
            rear = (rear+1)%(arr.length);
            arr[rear] = x;
            size++;
        }
    }

    public void dequeue() {
        if(!isEmpty()){
           front = (front+1)%(arr.length);
           size--;
           
           if(isEmpty()) {
               rear = -1; front = 0;
           }
        }
    }

    public int getFront() {
        
        if(!isEmpty()){
            return arr[front];
        }else{
            return -1;
        }
    }

    public int getRear() {
        
        if(isEmpty()) return -1;
        return arr[rear];
    }
}
