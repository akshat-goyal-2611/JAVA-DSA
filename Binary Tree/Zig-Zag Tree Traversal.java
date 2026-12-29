
class Solution {
    ArrayList<Integer> zigZagTraversal(Node root) {
        
        Stack<Node> st1 = new Stack<>();
        Stack<Node> st2 = new Stack<>();
        
        st1.add(root);
        
        int idx = 0;
        ArrayList<Integer> res = new ArrayList<>();
        
        while(!st1.isEmpty() || !st2.isEmpty()){
            
            if(idx%2 == 0){
                
                int size = st1.size();
                
                for(int i = 0; i < size; i++){
                    
                    Node node = st1.pop();
                    res.add(node.data);
                    
                    if(node.left != null)
                        st2.add(node.left);
                    
                    if(node.right != null)
                        st2.add(node.right);
                        
                }
            }else{
                
                int size = st2.size();
                
                for(int i = 0; i < size; i++){
                    
                    Node node = st2.pop();
                    res.add(node.data);
                    
                    if(node.right != null)
                        st1.add(node.right);
                    
                    if(node.left != null)
                        st1.add(node.left);
                }
            }
            
            idx++;
        }
        
        return res;
    }
}
