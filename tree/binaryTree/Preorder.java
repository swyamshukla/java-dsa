import org.w3c.dom.Node;

public class Preorder {
    

    static void preTraverse(Node root){
        if(root==null) return;
        System.out.println(root.data);
        preTraverse(root.left);
        preTraverse(root.right);
    }

    static int size(Node root){
        if(root==null) return 0;
        return 1+ size(root.left)+size(root.right);
    }


    public static class Node {
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data=data;
        left=null;
        right=null;
    }
        
    }


    public static void main(String[] args) {
        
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
        // preTraverse(root);
        int count=0;
       count= size(root);
        System.out.println(count);
    }
}
