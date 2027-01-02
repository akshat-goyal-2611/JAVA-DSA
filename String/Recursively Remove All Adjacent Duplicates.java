class Solution {
    public String removeUtil(String s) {
        
        while(true){
            
            StringBuilder sb = new StringBuilder();
            
            int i = 0;
            boolean flag = false;
            
            for(; i < s.length(); i++){
                
                boolean isDuplicate = false;
                
                while(i+1 < s.length() && s.charAt(i) == s.charAt(i+1)){
                    i++;
                    flag = true;
                    isDuplicate = true;
                }
                
                if(!isDuplicate){
                    sb.append(s.charAt(i));
                }
                
                
            }
            
            if(!flag)
                return sb.toString();
            
            s = sb.toString();
        }
    }
}
