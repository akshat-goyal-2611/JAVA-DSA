
class Solution {
    boolean findTarget(Node root, int target) {
        
        ArrayList<Integer> arr = new ArrayList<>();
        
        solve(root, arr);
        
        int i = 0, j = arr.size()-1;
        
        while(i < j){
            
            if(arr.get(i)+arr.get(j) == target)
                return true;
                
            else if(arr.get(i)+arr.get(j) < target){
                i++;
            }else{
                j--;
            }
        }
        
        return false;
    }
    
    public void solve(Node root, ArrayList<Integer> arr){
        
        if(root == null)
            return;
        
        solve(root.left, arr);
        arr.add(root.data);
        solve(root.right, arr);
    }
}
