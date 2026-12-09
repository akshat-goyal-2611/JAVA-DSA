class Solution {
    static String postToInfix(String s) {
        
        Stack<String> st = new Stack<>();
        
        for(char ch : s.toCharArray()){
            
            if((ch >='a' && ch <= 'z') || (ch >='A' && ch <= 'Z')){
                st.push(ch+"");
            }else{
                
                String v1 = st.pop();
                String v2 = st.pop();
                
                st.push("("+v2+ch+v1+")");
            }
        }
        
        return st.peek();
    }
}
