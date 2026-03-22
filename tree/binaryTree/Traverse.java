public class Traverse {
    
    static void display(Node parent){
        if(parent==null) return;  // base condition

        int leftData = (parent.left!=null) ? parent.left.data : -1;
        int rightData = (parent.right!=null) ? parent.right.data : -1;
        System.out.print(parent.data+"==> ");
        System.out.print(leftData+" , ");
        System.out.print(rightData);
        System.out.println();

        display(parent.left);
        display(parent.right);

    }

    static class Node {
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

        display(root);
    }
}
