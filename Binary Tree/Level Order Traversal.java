
class Solution {
    public ArrayList<Integer> levelOrder(Node root) {
        
        // find levels
        int size = levels(root);
        
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        
        for(int i = 0; i < size; i++){
            ArrayList<Integer> ele = new ArrayList<>();
            res.add(ele);
        }
        
        solve(root, res, 0);
        
        ArrayList<Integer> ans = new ArrayList<>();
        
        for(int i = 0; i < size; i++){
            for(int j = 0; j < res.get(i).size(); j++){
                ans.add(res.get(i).get(j));
            }
        }
        
        return ans;
    }
    
    public int levels(Node root){
        
        if(root == null) return 0;
        
        int left = levels(root.left);
        int right = levels(root.right);
        
        return 1+Math.max(left, right);
    }
    
    public void solve(Node root, ArrayList<ArrayList<Integer>> res, int lvl){
        
        if(root == null) return;
        
        res.get(lvl).add(root.data);
        solve(root.left, res, lvl+1);
        solve(root.right, res, lvl+1);
    }
}
