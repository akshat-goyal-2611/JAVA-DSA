class Solution {
    public ArrayList<Integer> nodesInRange(Node root, int low, int high) {
       
       ArrayList<Integer> res = new ArrayList<>();
       
       solve(root, low, high, res);
       
       return res;
        
    }
    
    public void solve(Node root, int l, int h,  ArrayList<Integer> res ){
        
        if(root == null)
            return;
        
        solve(root.left, l, h, res);
        
        if(root.data >= l && root.data <= h)
            res.add(root.data);
        
        solve(root.right, l, h, res);
    }
}
