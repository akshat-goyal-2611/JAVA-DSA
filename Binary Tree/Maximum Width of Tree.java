
class Solution {
    public int maxWidth(Node root) {
       
       Queue<Node> q = new LinkedList<>();
       
       int maxLen = 0;
       q.add(root);
       
       while(!q.isEmpty()){
                
           int size = q.size();
           maxLen = Math.max(maxLen, size);
           
           for(int i = 0; i < size; i++){
               
               Node node = q.remove();
               
               if(node.left != null)
                    q.add(node.left);
                
                if(node.right != null)
                    q.add(node.right);
                
           }
       }
       
       return maxLen;
    }
}
