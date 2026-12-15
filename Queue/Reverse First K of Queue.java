class Solution {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        
        if(k > q.size()) return q;
        
        Stack<Integer> st = new Stack<>();
        int n = q.size();
        
        for(int i = 1; i <= k; i++){
            st.push(q.remove());
        }
        
        while(!st.isEmpty()) q.add(st.pop());
        
        for(int i = 1; i <= n-k; i++){
            q.add(q.remove());
        }
        
        return q;
    }
}
