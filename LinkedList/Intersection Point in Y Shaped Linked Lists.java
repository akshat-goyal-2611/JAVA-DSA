
class Solution {
    Node intersectPoint(Node head1, Node head2) {
        
        // length of both list
        int len1 = 0, len2 = 0;
        
        Node t1 = head1, t2 = head2;
        
        while(t1 != null){
            t1 = t1.next;
            len1++;
        }
        
        while(t2 != null){
            t2 = t2.next;
            len2++;
        }
        
        t1 = head1;
        t2 = head2;
        
        if(len1 >= len2){
            
            for(int i = 0; i < len1-len2; i++){
                t1 = t1.next;
            }
        }else{
            
              for(int i = 0; i < len2-len1; i++){
                t2 = t2.next;
            }
        }
        
        while(t1 != null){
            
            if(t1 == t2) return t1;
            t1 = t1.next;
            t2 = t2.next;
        }
        
        return null;
        
        
    }
}
