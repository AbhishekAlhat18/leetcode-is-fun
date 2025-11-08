package linkedlist;//Segregate Odd and Even in Link List


public class P10_SegOddAndEven {

    private static class Node{
        int val;
        Node next;

        public Node(int val, Node next){
            this.val = val;
            this.next = next;
        }

        public Node (int val){
            this.val = val;
        }

    }

    private static class MyLinkList{
        Node head;

        private void add(Node node){
            if (this.head == null){
                this.head = node;
                return;
            }

            Node temp  = this.head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = node;
        }

        private void print(){
            Node temp = this.head;
            while(temp != null){
                System.out.print(temp.val +"->");
                temp =temp.next;
            }
            System.out.print("null");
            System.out.println();
        }


        public void segOddEven(){

            if (this.head  == null){
                System.out.println("List is Empty");
            }

            Node oddHead  = null;
            Node oddTail = null;
            Node evenHead = null;
            Node evenTail = null;


            Node temp = this.head;



            while(temp != null){

                Node nextNode = temp.next;  //store next node;
                temp.next = null;           //disconnect link for operating node;

                if (temp.val % 2 == 0){
                    if (evenHead == null){
                        evenHead = temp;
                        evenTail = temp;
                    }else{
                        evenTail.next = temp;
                        evenTail = temp;

                    }

                }else{
                    if (oddHead == null){
                        oddHead = temp;
                        oddTail = temp;
                    }else{
                       oddTail.next = temp;
                       oddTail = temp;
                    }

                }
                temp = nextNode;
            }

            if (evenHead != null) {
                evenTail.next = oddHead; // Attach odd list at the end of even list
                this.head = evenHead; // Update head to the new start
            } /*else {
                this.head = oddHead; // If no evens, head should be oddHead
            }*/

        }


        //Odd Even list based on indices
        private Node oddEvenList(){
            Node even = this.head.next;
            Node odd = this.head;
            Node evenHead = even;

            if(this.head == null || this.head.next == null){
                return this.head;
            }

            while(even != null && even.next != null){
                odd.next = even.next; //connect current odd pointer to next odd index
                odd = odd.next;     //move odd pointer

                even.next = odd.next;
                even = even.next;

            }

            odd.next = evenHead;
            return this.head;

        }

    }

    public static void main(String[] args) {
        MyLinkList list = new MyLinkList();


        list.add(new Node(2));
//        list.add(new Node(2));
        list.add(new Node(1));
//        list.add(new Node(4));
        list.add(new Node(3));
        list.add(new Node(5));
        list.add(new Node(6));
        list.add(new Node(4));
        list.add(new Node(7));

        list.print();
        list.oddEvenList();
        list.print();
    }



}
