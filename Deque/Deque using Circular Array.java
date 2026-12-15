class myDeque {
    
    int[] arr;
    int size = 0;
    int len;
    int front = 0, rear = -1;
    
    public myDeque(int n) {
        arr = new int[n];
        len = n;
    }

    public void insertFront(int x) {
        
    
        if(size < arr.length){
            front = (front-1+len)%(len);
            arr[front] = x;
            
            if(size == 0) rear = front;
            
            size++;
        }
    }

    public void insertRear(int x) {
        
         if(size < arr.length){
            rear = (rear+1)%(len);
            arr[rear] = x;
            
            if(size == 0) front = rear;
            
            size++;
        }
    }

    public void deleteFront() {
       
       if(size > 0){
           front = (front+1)%len;
        
           size--;
           
           if(size == 0){
               front = 0; rear = -1;
           }
       }
    }

    public void deleteRear() {
       
       if(size > 0){
           rear = (rear-1+len)%len;
           size--;
           
            if(size == 0){
               front = 0; rear = -1;
           }
       }
    }

    public int frontEle() {
        
        return size == 0? -1 : arr[front];
    }

    public int rearEle() {
       
       return size == 0? -1 : arr[rear];
    }
}
