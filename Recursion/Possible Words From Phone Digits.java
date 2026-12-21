class Solution {
    public ArrayList<String> possibleWords(int[] arr) {
        
        int n = arr.length;
        
        HashMap<Integer, String> mp = new HashMap<>();
        
        int var1 = 0;
        
        for(int j = 2; j <= 9; j++){
            
            StringBuilder sb = new StringBuilder();
            
            if(j == 7 || j == 9){
                
                for(int i = 0; i < 4; i++){
                    char ch = (char)(97+var1);
                    sb.append(ch);
                    var1++;
                }
                
                mp.put(j, sb.toString());
            }else{
                
                for(int i = 0; i < 3; i++){
                    char ch = (char)(97+var1);
                    sb.append(ch);
                    var1++;
                }
                
                mp.put(j, sb.toString());
                
            }
        }
     
        
        StringBuilder curr = new StringBuilder();
        ArrayList<String> res = new ArrayList<>();
    
        solve(arr, 0, curr, res, mp);
        
        return res;
    }
    
    public void solve(int[] arr, int i, StringBuilder curr,
    ArrayList<String> res, HashMap<Integer, String> mp){
        
        
        if(i == arr.length){
            
            res.add(curr.toString());
            return;
        }
        
        if(arr[i] == 0 || arr[i] == 1) {
            
            solve(arr, i+1, curr, res, mp);
            return;
        }
        
        else if(arr[i] == 7 || arr[i] == 9){
                
                for(int j = 0; j < 4; j++){
                    
                 curr.append(mp.get(arr[i]).charAt(j));
                solve(arr, i+1, curr, res, mp);
            
                curr.deleteCharAt(curr.length()-1);
                }
              
            }
            
       else { for(int j = 0; j < 3; j++){
            
            curr.append(mp.get(arr[i]).charAt(j));
            solve(arr, i+1, curr, res, mp);
            
            curr.deleteCharAt(curr.length()-1);
        }}
    }
}
