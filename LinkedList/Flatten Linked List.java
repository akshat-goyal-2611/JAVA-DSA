
class Solution {
    public Node flatten(Node head) {
        
        PriorityQueue<Node> pq = new
        PriorityQueue<>((a,b)->Integer.compare(a.data, b.data));
        
        Node temp = head;
        
        while(temp != null){
            pq.add(temp);
            temp = temp.next;
        }
        
        Node dummy = new Node(-1);
        Node tail= dummy;
        
        while(!pq.isEmpty()){
            
            Node top = pq.remove();
            tail.bottom = top;
            tail = tail.bottom;
            
            if(top.bottom != null){
                pq.add(top.bottom);
            }
        }
        
        return dummy.bottom;
    }
}
