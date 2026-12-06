class Solution {
    public String removePair(String s) {
        
        Stack<Character> st = new Stack<>();
        
        int n = s.length();
        
        for(int i = 0; i < n; i++){
            
            char ch = s.charAt(i);
            
            if(st.isEmpty()) st.push(ch);
            else{
                
                if(st.peek() == ch) st.pop();
                else{
                    st.push(ch);
                }
            }
        }
        
        StringBuilder res = new StringBuilder();
        
        while(!st.isEmpty()){
            res.insert(0, st.pop());
        }
        
        return res.length() != 0 ? res.toString() : "-1";
    }
}
