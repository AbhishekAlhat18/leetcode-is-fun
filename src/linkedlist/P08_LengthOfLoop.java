package linkedlist;

import java.util.HashMap;
import java.util.Map;

public class P08_LengthOfLoop {


    static class Node{
        int val ;
        Node next;


        public Node(int val){
            this.val = val;
        }

        public Node(int val, Node next){
            this.val= val;
            this.next = next;
        }
    }

    private static class MyLinkedList{

        Node head;

        public void add(Node node){
            if(this.head  == null){
                this.head = node;
                return;
            }
            Node temp = this.head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = node;
        }

        public void print(){
            if(this.head == null){
                System.out.println("List is empty");
                return;
            }
            Node temp = this.head;
            while(temp != null){
                System.out.print(temp.val +"->");
                temp = temp .next;

            }
            System.out.print("null");
            System.out.println();
        }

        //BruteForce
        //TC: O(n) + O(log(n))
        public int lengthOfCycle(Node head){

            Map<Node, Integer> map = new HashMap<>();   //SC: O(n)

            if (head == null){
                System.out.println("List is empty");
                return 0;
            }

            Node temp = head;
            int counter = 1;    //We are already at head
            int length = 0;
            while(temp != null){     //TC: O(n)

                 if (map.containsKey(temp)){      //Searching operation: O(1)
                     int val =   map.get(temp);
                     length = counter  - val;
                     return length;

                 }

                 map.put(temp,counter);   //Insertion is also O(1)
                 counter = counter + 1;   //Increment after storing
                 temp = temp.next;


            }
            System.out.println("Link List does not have any loop");
            return length;

        }


        private int lengthOfCycleOpt(Node head){

            if (this.head == null) {
                System.out.println("List is Empty");
                return -1;
            }

            Node slow = this.head;
            Node fast   = this.head;
            int length = 0;

            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;


                if (slow == fast){
                    slow = slow.next;
                    length = length + 1;
                    while(slow != fast){
                        slow = slow.next;
                        length++;
                    }
                    return length;
                }
            }
            System.out.println("Link List does not have any loop");
            return length;

        }

    }


    public static void main(String[] args) {
        MyLinkedList list   = new MyLinkedList();

        Node headNode = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(13);
        Node node4 = new Node(4);
        Node node5 = new Node (15);
        Node node6 = new Node (6);
        Node node7 = new Node (7);
        Node node8 = new Node (8);
        Node node9 = new Node (9,node3);


        list.add(headNode);
        list.add(node2);
        list.add(node3);
        list.add(node4);
        list.add(node5);
        list.add(node6);
        list.add(node7);
        list.add(node8);
        //list.add(node9);


        // list.print();
        // System.out.println(list.lengthOfCycle(headNode));

        System.out.println(list.lengthOfCycleOpt(headNode));



    }
}
