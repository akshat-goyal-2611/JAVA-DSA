class Solution {
    public boolean isBalanced(String s) {
        
         Stack<Character> st = new Stack<>();
         
         int n = s.length();
         
         for(int i = 0; i < n; i++){
             
             char ch = s.charAt(i);
             
             if(ch == '(' || ch == '[' || ch == '{') st.push(ch);
            else if(ch == ')'){
                if(st.isEmpty()) return false;
                if(st.peek() != '(') return false;
                st.pop();
                
            }else if(ch == ']'){
                if(st.isEmpty()) return false;
                if(st.peek() != '[') return false;
                st.pop();
                
            }else{
                
                if(st.isEmpty()) return false;
                if(st.peek() != '{') return false;
                st.pop(); 
            }
            
         }
         
         return st.isEmpty();
    }
}
