
class Solution {
    public ArrayList<Integer> bottomView(Node root) {
       
       TreeMap<Integer, int[]> mp = new TreeMap<>();
       
       solve(root, mp, 0, 0);
       
       ArrayList<Integer> res = new ArrayList<>();
       
       for(Map.Entry<Integer, int[]> entry : mp.entrySet()){
           
           int[] arr = entry.getValue();
           res.add(arr[0]);
       }
       
       return res;
    }
    
    public void solve(Node root, TreeMap<Integer, int[]> mp,
    int hd, int lvl){
        
        if(root == null)
            return;
        
        solve(root.right, mp, hd+1, lvl+1);
         solve(root.left, mp, hd-1, lvl+1);
        
        if(!mp.containsKey(hd) || lvl > mp.get(hd)[1]){
            mp.put(hd, new int[]{root.data, lvl});
        }
        
        
    }
}
