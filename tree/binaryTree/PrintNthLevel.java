public class PrintNthLevel {
   
    static void traverse(Node root){
        if (root==null) {
            return;
        }
        System.out.println(root.data);
        traverse(root.left);
        traverse(root.right);
    }


    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
        }
    }
    
    static void PrintNthLevel(r)
    public static void main(String[] args) {

        Node root = new Node(1); // root node level 1

        root.left=new Node(2); // level 2 left child
        root.right=new Node(3); // level 2 right child
        
        root.left.left = new Node(4); // level 3 left left child
        root.left.right = new Node(5); // level 3 left right child


        root.right.right= new Node(6); // level 3 right right child

        // traverse(root);



    }
}
