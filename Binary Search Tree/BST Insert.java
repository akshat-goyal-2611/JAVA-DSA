class Solution {
    public Node insert(Node root, int key) {
     
        while(root != null){
                
            if(root.data == key){
                break;
            }
            
            else if(key > root.data){
                if(root.right == null){
                    root.right = new Node(key);

                    break;
                    
                }else{
                    root = root.right;
                }
                
            }else {
                
                if(root.left == null){
                    root.left = new Node(key);
            
                    break;
                    
                }else{
                    root = root.left;
                }
            }
        }
        
        return root;
        
        
    }
}
