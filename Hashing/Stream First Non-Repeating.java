class Solution {
    public String firstNonRepeating(String s) {
        
        int n = s.length();
        
        int j = 0;
        HashMap<Character, Integer> mp = new HashMap<>();
        
        StringBuilder res = new StringBuilder();
        
        for(int i= 0; i < n; i++){
            
            char ch = s.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0)+1);
            
            while(j <= i && mp.get(s.charAt(j)) > 1) j++;
            
            if(j > i) res.append("#");
            else{
                res.append(s.charAt(j));
            }
        }
        
        return res.toString();
        
    }
}
