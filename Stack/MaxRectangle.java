class Solution {
    public int maxArea(int arr[][]) {
        
        int m = arr.length;
        int n = arr[0].length;
        
        for(int i = 1; i < m; i++){
            for(int j = 0; j < n; j++){
                
                if(arr[i][j] != 0){
                   
                    arr[i][j] = arr[i][j]+arr[i-1][j];
                }
            }
        }
    
        int maxArea = 0;
        
        for(int j = 0; j < m; j++){
            
             int[] row = arr[j];
             Stack<Integer> st = new Stack<>();
             
            for(int i = 0; i < n; i++){
             
            while(!st.isEmpty() && row[st.peek()] > row[i]){
                
                int top = st.pop();
                
                int w; int h = row[top];
                if(st.isEmpty()) w = (i);
                else{
                    w = i-st.peek()-1;
                }
                
                maxArea = Math.max(maxArea, w*h);
            }
            
            st.push(i);
            }
            
            while(!st.isEmpty()){
                
                  int top = st.pop();
                
                int w, h = row[top];
                if(st.isEmpty()) w = (n);
                else{
                    w = n-st.peek()-1;
                }
                
                maxArea = Math.max(maxArea, w*h);
            }
        }
        
        return maxArea;
    }
}
