import org.w3c.dom.Node;

public class MaxValue {
    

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

    static int maxValueFun(Node root,int max){
        if(root==null) return max;

        return Math.max(Math.max(maxValueFun(root.left, max),maxValueFun(root.right, max)), root.data);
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
        int maxValue=Integer.MIN_VALUE;
        System.out.println(maxValueFun(root, maxValue));



    }
}
