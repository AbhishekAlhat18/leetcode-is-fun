package linkedlist;

import java.util.*;

//Doubly LinkedList comes with a small cost of memory
public class P03_DoubleLinkedLIst {

    static class Node {
        int val;
        Node next;
        Node prev;


        public Node(int val, Node next, Node prev) {
            this.val = val;
            this.next = next;
            this.prev  =prev;
        }


        public Node(int val) {
            this.val = val;
            this.next = null;
            this.prev  = null;
        }

    }

    static class DoublyLinkedList{
        Node head;
        Node tail;


        public void add(int val){

            if (this.head == null){
                this.head = new Node(val);
                this.tail  = this.head;
                return;
            }

            Node current = this.head ;
            while(current.next != null){
                current = current.next;
            }
            current.next = new Node(val,null,current);
            this.tail = current.next;

        }

        public void addFirst(int val){
            if (this.head == null){
                this.head = new Node(val);
                this.tail = this.head;
                return;
            }

            //Node temp = this.head;
            this.head.prev = new Node(val,this.head,null);
            this.head = this.head.prev;

        }

        public void addLast(int val){
            if (this.head == null){
                this.head = new Node(val);
                this.tail = this.head;
                return;
            }

            Node temp = this.tail;
            temp.next = new Node(val,null, temp);
            this.tail = temp.next;

        }

        public boolean removeFirst(){
            if (this.head == null){
                System.out.println("List is empty");
                return false;
            }

            this.head = this.head.next;
            this.head.prev = null;
            return true;
        }

        public boolean removeLast(){
            if (this.head == null){
                System.out.println("List is empty");
                return false;
            }

           this.tail = this.tail.prev;
           this.tail.next =null;
           return true;

        }


        public boolean remove(int val){
            if(this.head.val ==  val){
                return removeFirst();
            }
            if (this.tail.val ==val){
                return removeLast();
            }

            Node current = this.head;
            while(current.val != val && current.next != null){
                current = current.next;
            }

            if (current.next == null){
                System.out.println("Element " +val+ " is not present in List");
                return false;
            }

            Node prevNode = current.prev;
            Node nextNode =  current.next;
            prevNode.next = current.next;
            nextNode.prev = prevNode;
            return true;

        }

        public void printForward(){

            //check if list is empty
            if (this.head == null){
                System.out.println("List is empty");
                return;
            }

            Node temp = this.head;
            while(temp != null){
                System.out.print(temp.val +"->");
                temp = temp.next;
            }
            System.out.print("null\n");


        }

        public void printBackward(){

            if (this.head == null) {
                System.out.println("List is empty");
                return;
            }


            Node temp = this.tail;
            while(temp != null){
                System.out.print(temp.val +"->");
                temp = temp.prev;
            }
            System.out.print("null\n");

        }


        //Below approach is not an ideal approach as it uses extra space for stack and two loops are used
        //TC : O(2n)
        //SC:  O(n)   //The stack size will grow as the size of list grows
        public boolean reverse(){

            if (this.head == null){
                System.out.println("List is empty");
                return false;
            }
            Stack<Integer> stack = new Stack<>();     //The stack size will grow as the size of list grows
            Node temp = this.head;
            while(temp!= null){              //TC : O(n)
                stack.push(temp.val);
                temp = temp.next;
            }
            temp = this.head;  //reset temp back to head
            while(temp!= null){              //TC: O(m)
                temp.val = stack.pop();
                temp = temp.next;
            }

            return true;

        }

        //Optimal Approach
        //TC = O(n)
        public boolean reverseList(){
            if (this.head == null){
                System.out.println("List is empty");
                return false;
            }

           Node current = this.head;
           Node prevNode = null;

            while(current !=  null){    //TC: O(n)

             current.prev  = current.next;

             current.next = prevNode;

             prevNode = current;

             current = current.prev;
            }

            this.head = prevNode;

            return true;
        }

    }

    public static void main(String[] args) {
        List<Integer> arr = List.of(21,31,41,51,31,99,31,81);
        DoublyLinkedList list = new DoublyLinkedList();

//        List<Integer> linkList = new LinkedList<>(Arrays.asList(101,102,103,107,103,109));
//        linkList.add(105);
//        linkList.remove(Integer.valueOf(103));
//        System.out.println(linkList);


//      Add elements in list
        list.add(arr.get(0));
        list.add(arr.get(1));
        list.add(arr.get(2));
        list.add(arr.get(3));
//        list.add(arr.get(4));
//        list.add(arr.get(5));
//        list.add(arr.get(6));
//        list.add(arr.get(7));


        list.printForward();
        System.out.println(list.reverseList());
        list.printForward();
        //System.out.println(list.remove(31));
        //list.printForward();
        //System.out.println(list.remove(31));

        //System.out.println(list.remove(61));
        //list.printForward();

        //Add First
        //list.addFirst(arr.get(5));

        //list.printForward();

        //Add at the end
        //list.addLast(arr.get(6));

        //list.printForward();

        //list.removeFirst();
        //list.removeFirst();
        //list.removeFirst();

        //list.printForward();

//        list.removeLast();
//        list.removeLast();


//        list.printForward();

        //print elements in reverse order
        //list.printBackward();


    }

}
