class Solution {
    static String decodedString(String s) {
       
       Stack<Character> st = new Stack<>();
       
       int n = s.length();
       
       for(int i = 0; i < n; i++){
           
           char ch = s.charAt(i);
           
           if(ch != ']') st.push(ch);
           else{
               
               StringBuilder substr = new StringBuilder();
               
               while(st.peek() != '[') substr.append(st.pop());
               
               st.pop();
               StringBuilder kStr = new StringBuilder();
               
               while(!st.isEmpty() && Character.isDigit(st.peek())) 
                    kStr.append(st.pop());
                
                reverse(substr);
                reverse(kStr);
                
                int k = Integer.parseInt(kStr.toString());
                
                StringBuilder sb = new StringBuilder();
                
                for(int j = 0; j < k; j++){
                    sb.append(substr);
                }
                
                for(int j = 0; j < sb.length(); j++){
                    st.push(sb.charAt(j));
                }
           }
       }
       
       StringBuilder res = new StringBuilder();
       
       while(!st.isEmpty()){
           res.insert(0, st.pop());
       }
       
       return res.toString();
    }
    
    public static void reverse(StringBuilder sb){
        
        
        int i = 0, j = sb.length()-1;
        
        while(i < j){
            
            char temp = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j, temp);
            
            i++; j--;
        }
    }
}
