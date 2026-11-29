
class Solution {
    Node sortedMerge(Node head1, Node head2) {
        
        Node t1 = head1, t2 = head2;
        Node dummy = new Node(0);
        
        Node temp = dummy;
        
        while(t1 != null && t2 != null){
            
            if(t1.data <= t2.data){
                temp.next = t1;
                temp = temp.next;
                t1= t1.next;
            }else{
                
                temp.next = t2;
                temp = temp.next;
                t2 = t2.next;
            }
        }
        
        while(t1 != null){
            temp.next = t1;
            temp = temp.next;
            t1 = t1.next;
        }
        
         while(t2 != null){
            temp.next = t2;
            temp = temp.next;
            t2 = t2.next;
        }
        
        return dummy.next;
        
    }
}
