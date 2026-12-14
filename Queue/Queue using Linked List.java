// Node class
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}

// Queue class
class myQueue {
    
    Node head;
    int size = 0;
    public myQueue() {
       
        head = null;
    }

    public boolean isEmpty() {
        return head==null;
    }

    public void enqueue(int x) {
        
        Node newNode = new Node(x);
        if(head == null){
            head = newNode;
        }else{
            
            Node temp = head;
            while(temp.next != null) temp = temp.next;
            
            temp.next = newNode;
        }
        
        size++;
    }

    public void dequeue() {
        
        if(head != null) {
            head = head.next;
            size--;
        }
    }

    public int getFront() {
        return head != null? head.data : -1;
    }

    public int size() {
        return size;
    }
}
