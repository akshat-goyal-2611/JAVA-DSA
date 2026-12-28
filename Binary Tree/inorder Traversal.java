class Solution {
    public ArrayList<Integer> inOrder(Node root) {
        
        ArrayList<Integer> res = new ArrayList<>();
        
        Stack<Node> st = new Stack<>();
        
        Node node = root;
        
        while(true){
            
            if(node == null) return res;
            
            if(node.left != null){
                st.push(node);
                node = node.left;
                
            }
            
            else{
                
                res.add(node.data);
                
                if(node.right != null) 
                    node = node.right;
                else{
                    
                    while(!st.isEmpty() && st.peek().right == null){
                        res.add(st.pop().data);
                    }
                    
                    // Node x;
                    if(!st.isEmpty()){
                        Node x = st.pop();
                        res.add(x.data);
                        node = x.right;
                    }else{
                        
                        node = null;
                    }
                    
                    
                }
            }
        }
    }
}
