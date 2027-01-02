class Solution {
    ArrayList<Integer> search(String pat, String txt) {
       
       // compute LPS
       
       int n = txt.length();
       int m = pat.length();
       
       int[] lps = new int[m];
       
       computeLPS(lps, pat);
       
       ArrayList<Integer> res = new ArrayList<>();
       
       int i = 0, j = 0;
       
       while(i < n){
           
           if(txt.charAt(i) == pat.charAt(j)){
               i++;
               j++;
               
               if(j == m){
                   res.add(i-j);
                   j = lps[j-1];
                   
               }
           }else{
               
               if(j > 0){
                   j = lps[j-1];
               }else{
                   i++;
               }
           }
       }
       
       return res;
    }
    
    public void computeLPS(int[] lps, String pat){
        
        lps[0] = 0;
        int i = 1;
        int len = 0;
        
        while(i < pat.length()){
            
            if(pat.charAt(len) == pat.charAt(i)){
                len++;
                lps[i] = len;
                i++;
                
            }else{
                
                if(len > 0){
                    len = lps[len-1];
                }else{
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }
}
