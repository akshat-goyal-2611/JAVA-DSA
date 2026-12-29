class Solution {
    public ArrayList<Integer> rightView(Node root) {
        
        ArrayList<Integer> res = new ArrayList<>();
        
        solve(root, res, 0);
        
        return res;
    }
    
    public void solve(Node root, ArrayList<Integer> res,
    int lvl){
        
        if(root == null)
            return;
            
        if(lvl == res.size())
            res.add(root.data);
        
        solve(root.right, res, lvl+1);
        solve(root.left, res, lvl+1);
    }
}
