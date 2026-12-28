
class Solution {
    public boolean areMirror(Node a1, Node b1) {
     
        Queue<Node> q1 = new LinkedList<>();
        Queue<Node> q2 = new LinkedList<>();

        q1.add(a1);
        q2.add(b1);

        while(!q1.isEmpty() && !q2.isEmpty()){

            Node a = q1.remove();
            Node b = q2.remove();

            if(a == null && b == null)
             continue;

             if(a == null || b == null)
                 return false;

             if(a.data != b.data)
                 return false;

             q1.add(a.right);
             q1.add(a.left);

             q2.add(b.left);
             q2.add(b.right);
        }

        return true;
        
    }
}
