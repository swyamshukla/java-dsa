public class TreeOperations {
    
    static void traverse(Node root){
        if(root==null) return;
        System.out.println(root.data);
        traverse(root.left);
        traverse(root.right);
    }

    static int sum(Node root){
        if(root==null) return 0;
        return root.data+sum(root.left)+sum(root.right);
    }

    static int heightTree(Node root){
        if(root==null) return 0;

        return 1+Math.max(heightTree(root.left),heightTree(root.right));
    }


    static class  Node {
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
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
        
        // traverse(root);
        System.out.println(sum(root));
        System.out.println(heightTree(root));
    }

}
