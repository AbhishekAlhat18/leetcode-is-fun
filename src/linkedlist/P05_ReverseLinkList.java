package linkedlist;

import java.util.Stack;

public class P05_ReverseLinkList {

    static class Node {
        int val;
        Node next;


        public Node(int val) {
            this.val = val;
            this.next = null;

        }


    }


    private  static class MyLinkedList {
        Node head;

        private void add(int val) {
            if (this.head == null) {
                this.head = new Node(val);
                return;
            }

            Node node = new Node(val);
            Node temp = this.head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = node;

        }

        private void print() {

            Node temp = this.head;

            while (temp != null) {
                System.out.print(temp.val + "->");
                temp = temp.next;

            }
            System.out.print("null");
            System.out.println();

        }

        //Not optimal Approach
        //TC: O(2n)
        //SC: O(n)
        public void reverse() {

            Stack<Integer> stack = new Stack<>();  //SC: O(n)

            Node temp = this.head;
            while (temp != null) {          //TC: O(n)
                stack.push(temp.val);
                temp = temp.next;
            }


            Node current = this.head;

            while(current != null){   //TC: O(n)
                current.val = stack.pop();
                current = current.next;

            }
        }

        public void reverseOpt(){
            if (this.head  == null){
                System.out.println("List is empty");
                return;
            }

            Node prevNode  = null;
            Node temp = this.head;


            while (temp != null){
                Node front = temp.next;

                temp.next = prevNode;

                prevNode = temp;

                temp  = front;

            }
            this.head = prevNode;
        }


        public Node reverseOptRecur(Node head){

            if(head == null || head.next == null){
                return head;
            }

            Node newHead = reverseOptRecur(head.next);

            Node front = head.next;

            front.next  = head;

            head.next = null;

            return newHead;
        }



    }

    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();

        list.add(95);
        list.add(85);
        list.add(75);
        list.add(65);
        list.add(97);

        list.print();

        //Recursive
        Node newHead  = list.reverseOptRecur(list.head);
        System.out.println("new head: " +newHead.val);

        while(newHead != null){
            System.out.print(newHead.val +"->");
            newHead = newHead.next;
        }
        System.out.println("null");
        System.out.println();

    }


}