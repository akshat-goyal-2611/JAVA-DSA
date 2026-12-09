class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        
        int n = arr.length;
        ArrayList<Integer> nge = new ArrayList<>(Collections.nCopies(n, 0));
        
        
        Stack<Integer> st = new Stack<>();
        
        for(int i = n-1; i >= 0; i--){
            
            while(!st.isEmpty() && arr[i] >= st.peek()){
                st.pop();
            }
            
            if(st.isEmpty()) nge.set(i, -1);
            else nge.set(i,st.peek());
            
            st.push(arr[i]);
        }
        
        return nge;
    }
}
