
class Solution {
    Node removeDuplicates(Node head) {
        
        if(head.next == null) return head;
        
        if(head.data != head.next.data){
            removeDuplicates(head.next);
        }else{
            
            head.next = head.next.next;
            removeDuplicates(head);
        }
        
        return head;
        
    }
}
