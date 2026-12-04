
class Solution {
    public Node addTwoLists(Node head1, Node head2) {
       
       while(head1.next != null && head1.data == 0){
           head1 = head1.next;
       }
       
        while(head2.next != null && head2.data == 0){
           head2 = head2.next;
       }
       
        if(head1.data == 0) return head2;
       if(head2.data == 0) return head1;
        
       head1 = reverse(head1);
       head2 = reverse(head2);
       
       Node dummy = new Node(-1);
       Node temp = dummy;
       
       int carry = 0;
       
       while(head1 != null || head2 != null || carry != 0){
           
           int first = head1 != null? head1.data : 0;
           int sec = head2 != null? head2.data : 0;
           
           int add = first+sec+carry;
           
           int sum = (add%10);
           carry = add/10;
           
           temp.next = new Node(sum);
           temp = temp.next;
           
           if(head1 != null) head1 = head1.next;
           if(head2 != null) head2 = head2.next;
       }
       
      return reverse(dummy.next);
        
    }
    
    public Node reverse(Node head){
        
        Node curr = head, prev = null;
        
        while(curr != null){
            
            Node Next = curr.next;
            
            curr.next = prev;
            prev = curr;
            curr = Next;
        }
        
        return prev;
    }
}
