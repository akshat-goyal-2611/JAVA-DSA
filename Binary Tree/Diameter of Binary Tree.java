
class Solution {
    public int diameter(Node root) {
        
        int[] cnt = new int[1];
     
        solve(root, cnt);
        return cnt[0];
    }
    
    public int solve(Node root, int[] cnt){
        
        if(root == null) return 0;
        
        int left = solve(root.left, cnt);
        int right = solve(root.right, cnt);
        
        cnt[0] = Math.max(cnt[0], left+right);
        
        return 1+Math.max(left,right);
    }
}
