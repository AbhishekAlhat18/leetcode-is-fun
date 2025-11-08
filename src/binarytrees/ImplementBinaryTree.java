package binarytrees;

public class ImplementBinaryTree {

  private static class Node{

      private int data;

      private Node left;

      private Node right;

      public Node(int data){
          this.data = data;
          this.left = null;
          this.right = null;
      }


  }

    public static void main(String[] args) {

      //Creating the root.
      Node root = new Node(8);

      //Creating a left child of root
      root.left = new Node(1);

      //Creating a right child of root
      root.right = new Node(5);

      root.left.right = new Node(7);

      root.left.right.right = new Node(10);

      root.right.left = new Node(10);

      root.right.left.left = new Node(6);

      root.right.right = new Node(6);

    }
}
