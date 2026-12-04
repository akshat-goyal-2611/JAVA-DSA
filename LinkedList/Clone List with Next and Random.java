
class Solution {
    public Node cloneLinkedList(Node head) {
        
        Node dummy = new Node(0);
        
        Node temp = dummy;
        
        HashMap<Node, Node> mp = new HashMap<>();
        
        Node t1 = head;
        
        while(head != null){
            
            temp.next = new Node(head.data);
            temp= temp.next;
            mp.put(head, temp);
            head = head.next;
        }
        
        while(t1 != null){
            
            if(t1.random != null){
                mp.get(t1).random =  mp.get(t1.random);
            }
            
            t1 = t1.next;
        }
        
        return dummy.next;
        
    }
}
