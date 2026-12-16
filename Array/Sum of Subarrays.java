class Solution {
    public int subarraySum(int[] arr) {
        
        int n = arr.length;
        
        int sum = 0;
        
        for(int i = 0; i < n; i++){
            
            sum += ((n-i)*(i+1)*arr[i]);
        }
        
        return sum;
        
    }
}
