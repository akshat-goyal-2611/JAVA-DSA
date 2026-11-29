class Solution {
    public Node mergeKLists(Node[] arr) {
        
        PriorityQueue<Pair> pq = new
        PriorityQueue<>((a,b)->Integer.compare(a.val, b.val));
        
        int n = arr.length;
        
        for(int i = 0; i < n; i++){
            
            Node gh = arr[i];
            while(gh != null){
                
                pq.add(new Pair(gh.data, gh));
                gh = gh.next;
            }
            
            
        }
        
        Node res = pq.peek().node;
        
        while(!pq.isEmpty()){
            
            Node first = pq.remove().node;
            
            
            if(!pq.isEmpty()){
                Node sec = pq.peek().node;
                first.next = sec;
            }else{
                
                first.next = null;
            }
        }
        
        return res;
        
    }
}
class Pair{
    
    int val;
    Node node;
    
    Pair(int val, Node node){
        this.val = val;
        this.node = node;
    }
}
