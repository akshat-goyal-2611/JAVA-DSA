class Solution {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        
        ArrayList<Integer> res = new ArrayList<>(Collections.nCopies(arr.length, 0));
        
        int n = arr.length;
        
        Stack<Integer> st = new Stack<>();
        
        for(int i = 0; i < n; i++){
                
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]){
                st.pop();
            }
            
            if(!st.isEmpty()) res.set(i, i-st.peek());
            else res.set(i, i+1);
            
            st.push(i);
        }
        
        return res;
    }
}
