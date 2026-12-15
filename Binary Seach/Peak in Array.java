class Solution {
    public int peakElement(int[] arr) {
       
       int n = arr.length;
       
       if(n == 1) return 0;
       if(arr[0] > arr[1]) return 0;
       if(arr[n-1] > arr[n-2]) return n-1;
       
       int s = 1, e = n-2;
       
       while(s <= e ){
           
           int mid = (s+e)/2;
           if(arr[mid] > arr[mid-1] && arr[mid] > arr[mid+1]) return mid;
           
           else if(arr[mid] < arr[mid-1]) e = mid-1;
           else s = mid+1;
       }
       
       return 0;
        
    }
}
