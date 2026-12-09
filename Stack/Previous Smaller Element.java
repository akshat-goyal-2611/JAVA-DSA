class Solution {
    public static ArrayList<Integer> prevSmaller(int[] arr) {
       
       Stack<Integer> st = new Stack<>();
       
       int n = arr.length;
       
       ArrayList<Integer> pse = new ArrayList<>();
       
       for(int i = 0; i < n; i++){
           pse.add(-1);
       }
       
       for(int i = 0; i < n; i++){
               
            while(!st.isEmpty() && st.peek() >= arr[i]){
                st.pop();
            }
            
            if(!st.isEmpty()) pse.set(i, st.peek());
            else pse.set(i, -1);
            
            st.push(arr[i]);
       }
       
       return pse;
    }
}
