class Solution {
    public String removeKdig(String s, int k) {
        
        if(s.length() <= k) return "0";
        
        Stack<Character> st = new Stack<>();
        
        for(char ch : s.toCharArray()){
            
            while(!st.isEmpty() && st.peek() > ch && k > 0){
                st.pop();
                k--;
            }
            
            st.push(ch);
        
        }
        
        StringBuilder res = new StringBuilder();
        
        while(!st.isEmpty() && k > 0)
             {
                 st.pop();
                 k--;
             }
     
        
        while(!st.isEmpty()){
            res.append(st.pop());
        }
        
        res.reverse();
        
        int i = 0;
        
        while(i < res.length() && res.charAt(i) == '0'){
            i++;
        }
        
        String str = res.substring(i);
        
        return str.length() == 0? "0":str;
    }
    
    public boolean canAdd(Stack<Character> st, char ch){
        
        return st.isEmpty()&&ch=='0';
    }
}
