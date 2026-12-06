
class myStack {
    
    Node head;
    int size = 0;
    
    public myStack() {
        
    }

    public boolean isEmpty() {
       return head == null;
    }

    public void push(int x) {
        Node newNode = new Node(x);
        
        if(head == null) head = newNode;
        else{
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public void pop() {
        
        if(head != null){
            head = head.next;
            size--;
        }
    }

    public int peek() {
        
        if(head != null) return head.data;
        return -1;
    }

    public int size() {
        return size;
    }
}
