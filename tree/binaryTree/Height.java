public class Height {
    


    static int heightTree(Node root){
        if(root==null) return 0;

        return 1+Math.max(heightTree(root.left),heightTree(root.right));
    }



   public static void main(String[] var0) {
 Node root = new Node(1); 
        Node A2 = new Node(2); // left node of root
        Node A3 = new Node(3); // right node of root

        root.left=A2;  
        root.right=A3;  

        Node B4 = new Node(4);  // left node of root.left
        Node B5 = new Node(5); // right node of root.left

        Node B6 = new Node(6); // right node of root.right

        A2.left=B4;
        A2.right=B5;

        A3.right=B6;


      System.out.println( heightTree(root));

   }

   public static class Node {
      int data;
      Node left;
      Node right;

      Node(int var1) {
         this.data = var1;
         this.left = null;
         this.right = null;
      }
   }
}
