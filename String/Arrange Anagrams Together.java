class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        
        ArrayList<ArrayList<String>> res = new ArrayList<>();
        
        HashMap<String, Integer> mp = new HashMap<>();
        
        int n = arr.length;
        
        for(int i = 0; i < n; i++){
            
            String hash = generateHash(arr[i]);
            
            if(!mp.containsKey(hash)){
                
                mp.put(hash, res.size());
                
                ArrayList<String> ele = new ArrayList<>();
                
                ele.add(arr[i]);
                res.add(ele);
            }else{
                
                res.get(mp.get(hash)).add(arr[i]);
            }
        }
        
        return res;
    }
    
    public String generateHash(String str){
        
        int[] freq = new int[26];
        
        for(char ch : str.toCharArray()){
            
            freq[ch-'a']++;
        }
        
        return Arrays.toString(freq);
    }
}
