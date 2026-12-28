
class Solution {
  public ArrayList<Integer> postOrder(Node root) {

    ArrayList<Integer> res = new ArrayList<>();

    Node node = root;

    Stack<Node> st = new Stack<>();

    while (true) {

      if (node == null)
        break;

      res.add(node.data);

      if (node.right != null) {
        if(node.left != null) st.push(node);
        node = node.right;
      } else {

        if (node.left != null)
        {
          node = node.left;
        }
        else {
          if (!st.isEmpty())
            node = st.pop().left;
          else
            node = null;
        }
      }
    }
    
    int i = 0, j = res.size()-1;
    
    while(i < j){
        
        int temp = res.get(i);
        res.set(i, res.get(j));
        res.set(j, temp);
        i++; j--;
    }
    
    return res;
  }
}
