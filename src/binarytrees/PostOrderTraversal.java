package binarytrees;//Post order Traversal is  left->right->root

public class PostOrderTraversal {

    private static class Node{

        private int data;
        private Node left;
        private Node right;

        public Node(int data){
            this.data = data;
            this.left  = null;
            this.right = null;

        }

    }

    private static void POTraversal(Node root){
     //Define Base case
        if(root == null){
            return;
        }

        POTraversal(root.left);  //Traverse the left child until child is null
        POTraversal(root.right);  //Traverse the right child until child is null
        System.out.print(root.data + " "); //print data

    }


    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);

        root.left.left = new Node(4);

        root.left.right = new Node(5);

        root.left.right.left = new Node(6);

        root.right = new Node(3);

        root.right.left = new Node(7);

        root.right.right = new Node(8);

        root.right.right.left = new Node(9);

        root.right.right.right = new Node(10);

        POTraversal(root);



    }
}
