package linkedlist;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class P06_CycleInList {

    static class Node {
        int val;
        Node next;

        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }

        public Node(int val) {
            this.val = val;
        }

    }
   private static class MyLinkedList{

            Node head;

            public void add(int val){
                if (this.head == null){
                    this.head  = new Node(val);
                    return;
                }

                Node temp  = this.head;
                while(temp.next != null){
                    temp  =temp.next;
                }
                temp.next = new Node(val);

            }

            public void print(Node head){

                Node temp = head;

                while(temp!= null){
                    System.out.print(temp.val +"->");
                    temp = temp.next;
                }
                System.out.print("null");
                System.out.println();

            }

            //BruteForce
            //TC: O(n) * 2 * O(log(n))
            //SC: O(n)
            public boolean detect(Node head){

                Map<Node,Integer> map = new HashMap<>();   //SC : O(n)

                //Set<Integer> set = new HashSet<>(); We can use set instead of map

                Node temp = head;

                while(temp!=null){    //TC O(n)

                    if (map.containsKey(temp)){   //TC for searching:  O(log(n))
                        return true;
                    }
                    map.put(temp,1);              //TC for inserting:  O(log(n))

                    temp = temp.next;


                }
                return false;
            }


            //Optimal Approach

       public boolean detectCycleOpt(Node head){

                Node slow = head;
                Node fast = head;

                while(fast != null && fast.next!= null){

                    slow = slow.next;
                    fast = fast.next.next;

                    if (slow == fast){
                        return true;
                    }

                }
                return false;
       }

    }

    public static void main(String[] args){
        MyLinkedList list  = new MyLinkedList();
//        list.add(85);
//        list.add(27);
//        list.add(95);
//        list.add(100);
//        list.add(105);

        Node headNode = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);
        Node fifth = new Node(5);

        headNode.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;
        // Create a loop
        fifth.next = third;

        boolean cycleDetected = list.detectCycleOpt(headNode);
        System.out.println(cycleDetected);



//        list.print(headNode);

    }
}


