class Solution {
    public ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {
       
       int n = arr.length;
       
       Deque<Pair> dq = new ArrayDeque<>();
       
       // insert first k elements
       for(int i = 0; i < k; i++){
           
           while(!dq.isEmpty() && dq.getLast().ele <= arr[i]) dq.removeLast();
           
           dq.addLast(new Pair(arr[i], i));
       }
       
       ArrayList<Integer> res = new ArrayList<>();
       
       res.add(dq.peek().ele);
       
       for(int i = k; i < n; i++){
           
           if(dq.peek().idx == (i-k)) dq.remove();
           
            while(!dq.isEmpty() && dq.getLast().ele <= arr[i]) dq.removeLast();
            
            dq.addLast(new Pair(arr[i], i));
            
            res.add(dq.peek().ele);
       }
       
       return res;
    }
}

class Pair{
    
    int ele;
    int idx;
    
    Pair(int ele, int idx){
        this.ele = ele;
        this.idx = idx;
    }
}
