package linkedlist;//Find mid of linked list.

public class P04_FindMiddleOfList {

    static class Node{
        int val;
        Node next;

        public Node(int val, Node next){
          this.val = val;
          this.next = next;
      }

        public Node(int val){
            this.val = val;
            this.next = null;

        }

    }

    private static class MyLinkedList{

        Node head;


        public void add(Node node){

            if (this.head == null){
                this.head = node;
                return;
            }

            Node temp = this.head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = node;

        }


        private void remove(Node node){

            if (this.head == null){
                System.out.println("List is empty");
                return;
            }

                //Not an optimal approach
//              Node temp = this.head;
//              while(temp.next != node){
//                  temp =  temp.next;
//              }
//              temp.next = node.next;


            node.val = node.next.val;
            node.next = node.next.next;


        }

        public void print(){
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


        //Brute force Approach
        //TC = O(n + n/2) ~ O(n)
        //SC = O(1)
        public int findMidBrute(){
            if (this.head == null){
                System.out.println("List is empty");
                return 0;
            }


            Node temp = this.head;
            int count = 1;
            while(temp.next != null){        //TC O(n)
                temp = temp.next;
                count++;
            }


            int mid = (count/2) + 1;

            temp = this.head;
            count = 1;

            while(count != mid){           //TC O(n/2)
                temp = temp.next;
                count++;
            }

            return temp.val;

        }

        //TC : O(n/2)
        public int findMidOpt(){

            if (this.head == null){
                System.out.println("List is empty");
                return 0;
            }
            Node fast = this.head;
            Node slow = this.head;

            while(fast != null && fast.next != null   ){   //TC O(n/2)
                fast = fast.next.next;
                slow = slow.next;
            }

            return slow.val;

        }

    }


    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();

        Node node1 = new Node(21);
        Node node2 = new Node(76);
        Node node3 = new Node(85);
        Node node4 = new Node(91);
        Node node5 = new Node(42);
//        Node node6 = new Node(55);
//        Node node7 = new Node(80);
//        Node node8 = new Node(90);

        list.add(node1);
        list.add(node2);
        list.add(node3);
        list.add(node4);
        list.add(node5);
//        list.add(node5);
//        list.add(node6);
//        list.add(node7);
//        list.add(node8);

        list.print();

        //list.remove(node4);   //65

        System.out.println("Mid: " +list.findMidOpt());

        list.print();


    }


}
