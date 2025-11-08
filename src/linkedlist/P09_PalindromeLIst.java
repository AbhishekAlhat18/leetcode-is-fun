package linkedlist;

import java.util.Stack;

public class P09_PalindromeLIst {

  private static class Node{
      int val;
      Node next;

      public Node(int val, Node next){
          this.val = val;
          this.next = next;
      }

      public Node(int val){
          this .val = val;
      }
  }

  private static class myLinkList{
      Node head;

      private void add(Node node){
          if(this.head == null){
              this.head = node;
              return;
          }
          Node temp = this.head;
          while(temp.next != null){
              temp  = temp.next;
          }
          temp.next = node;
      }

      private  void print(){
          if (this.head == null){
              System.out.println("List is empty");
              return;
          }
          Node temp = this.head;
          while(temp != null){
              System.out.print(temp.val +"->");
              temp = temp.next;

          }
          System.out.print("null");
          System.out.println();
      }

      //Brute Force
      // TC: O(2n)
      // SC: O(n)
      private boolean isPalindrome(){
          Stack<Integer> stack = new Stack<>();   //SC: O(n)
          Node temp = this.head;
          while(temp != null){      //TC: O(n)
              stack.push(temp.val);  //TC = O(1)
              temp = temp.next;
          }
          Node current  = this.head;
          while(current != null){   //TC: O(n)
              if (current.val != stack.pop()){
                  return false;
              }
              current = current.next;
          }
          return true;

      }

      private boolean isPalindromeOpt(){
          //First we will find middle node
          Node slow = this.head;
          Node fast = this.head;

          while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;
          }

          Node midNode = slow;
          Node headOfReversedLinkList = reverseLinkList(midNode);

          Node currentForReversedLinkList = headOfReversedLinkList;
          Node temp = this.head;

          while(temp != null  && currentForReversedLinkList != null){
              if (temp.val != currentForReversedLinkList.val){
                  //reverse link list again to its original form
                  reverseLinkList(headOfReversedLinkList);
                  return false;
              }
              temp = temp.next;
              currentForReversedLinkList = currentForReversedLinkList.next;

          }
          return true;

      }

      private Node reverseLinkList(Node midNode) {
          Node prevNode  = null;
          Node current = midNode;

          while(current != null){
            Node front  = current.next;   //store

            current.next = prevNode;   //dis- connect the link

            prevNode = current;     //move the pointer

            current = front;       //move the pointer

          }

          return prevNode;    //This is head of new Link List

      }

  }


    public static void main(String[] args) {
        myLinkList list = new myLinkList();
        list.add(new Node(1));
        list.add(new Node(2));
        list.add(new Node(3));
        list.add(new Node(3));
        list.add(new Node(2));
        list.add(new Node(1));

        list.print();
        System.out.println(list.isPalindromeOpt());
        list.print();

    }


}
