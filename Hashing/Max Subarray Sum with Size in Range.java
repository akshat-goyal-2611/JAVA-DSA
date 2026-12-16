class Solution {
    public int maxSubarrSum(int[] arr, int a, int b) {
        
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        
        int n = arr.length;
        
        int[] preSum = new int[n];
        
        preSum[0] = arr[0];
        
        for(int i = 1; i < n; i++){
            
            preSum[i] = arr[i]+preSum[i-1];
        }
        
        // int idx = 0;
        
        int max = preSum[a-1];
        tm.put(0, 1);
        
        for(int i = a; i < n; i++){
            
            tm.put(preSum[i-a], tm.getOrDefault(preSum[i-a], 0)+1);
            
            if(i == b){
                
                int freq = tm.get(0);
                
                tm.put(0, freq-1);
                
                if(tm.get(0) == 0) tm.remove(0);
                
            }
            
            if(i > b){
                
                int freq = tm.get(preSum[i-b-1]);
                
                tm.put(preSum[i-b-1], freq-1);
                
                if(tm.get(preSum[i-b-1]) == 0) tm.remove(preSum[i-b-1]);
            }
            
            int min = tm.firstKey();
            
            max = Math.max(preSum[i]-min, max);
            
            // System.out.println(max);
        }
        
        return max;
    }
}
