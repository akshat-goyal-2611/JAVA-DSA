class Solution {
    public int celebrity(int mat[][]) {
       
       int n = mat.length;
       
       Stack<Integer> st = new Stack<>();
       
       for(int i = 0; i < n; i++) st.push(i);
       
       while(st.size() != 1){
           
           int v1 = st.pop();
           int v2 = st.pop();
           
           if(mat[v1][v2] == 1){
               st.push(v2);
           }else{
               st.push(v1);
           }
       }
       
       int p = st.pop();
       
       for(int i = 0; i < n; i++){
           
           if(i == p) continue;
           
           if(mat[p][i] == 1 || mat[i][p] == 0) return -1;
       }
       
       return p;
    }
}
