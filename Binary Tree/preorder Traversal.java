class Solution {
    public ArrayList<Integer> preOrder(Node root) {
        
        Stack<Node> st = new Stack<>();
        
        ArrayList<Integer> res = new ArrayList<>();
        
        while(true){
            
            if(root == null) return res;
            
            if(root.left != null){
                res.add(root.data);
                if(root.right != null) st.push(root);
                root = root.left;
            }else{
                
                res.add(root.data);
                
                if(root.right != null){
                    root = root.right;
                }else{
                    
                    if(!st.isEmpty()){
                        Node top = st.pop();
                        root = top.right;
                    }else{
                        root = null;
                    }
                }
            }
        }
       
    }
}
