package linkedlist;

public class P11_DeletingNthNode {

    private static class Node{
        int val;
        Node next;

        public Node(int val, Node next){
            this.val = val;
            this.next = next;

        }
        public Node(int val){
            this.val = val;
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
               temp = temp.next;
            }
            temp.next = node;
        }

        private void print(){
            if (this.head == null){
                System.out.println("List is empty");
            }

            Node temp = this.head;
            while(temp!=null){
                System.out.print(temp.val+"->");
                temp =temp.next;
            }
            System.out.print("null");
            System.out.println();

        }

        // To delete Nth node from start
        private void deleteNode(int n){

            if(head == null){
                System.out.println("Cannot delete node. List is Empty");
            }

            Node temp = this.head;
            Node prevNode = null;
            int counter = 1;

            //To delete head node
            if (n == counter){
                this.head = this.head.next;
                return;
            }

            while(temp != null){
                prevNode = temp;
                temp = temp.next;
                counter++;

                if(temp!= null && temp.next == null && counter == n){
                    prevNode.next = null;
                    return;
                }

                if (temp != null && counter == n){
                    prevNode.next = temp.next;
                    return;
                }
            }
            System.out.println("N is invalid");

        }


        //To delete Node form end
        //Brute force approach;
        //Time Complexity : O(n) + O(n)
        private void deleteNodeFromEnd(int n){
            if(this.head  == null) {
                System.out.println("List is empty");
                return;

            }
            //step 1: Find length of list
                int length = 1;
                Node temp = this.head;
                while(temp.next != null){           //TC: O(n)
                    temp = temp.next ;
                    length++;
                }

            //step 2: Nth node node from start  = L-N
            Node prevNode  = null;
            Node current  = this.head;
            int counter  = 1;
            int deleteNodeAt = (length  - n) + 1;

            while(current != null){ //TC: O(n)

                //To delete head node(last node from end when n = length
                if(deleteNodeAt == counter){
                    this.head = this.head.next;
                    return;
                }

                prevNode  = current;
                current = current.next;
                counter++;

                //To delete end node(first node from end when  n = 1)
                if (current != null && current.next == null && deleteNodeAt == counter ){
                    prevNode.next = null;
                    return;
                }

                //To delete middle node
                if (current != null && deleteNodeAt == counter){
                   prevNode.next = current.next;
                   return;
                }


            }

        }
        //Optimal Approach

        private void deleteNodeOpt(int n){

            System.out.println("Delete node from end using two pointer approach");

            if (this.head == null){
                System.out.println("List is empty");
                return;
            }

            Node slow = this.head;
            Node fast = this.head;

            int i = 0;
            while(i<n){
                fast = fast.next;
                i++;
            }

            if (fast == null){
                this.head = this.head.next;
                return;
            }

            while(fast != null){
                slow = slow.next;
                fast = fast.next;
            }

            Node deleteNode = slow.next;
            slow.next = slow.next.next;
            deleteNode =null;

        }

    }

    public static void main(String[] args) {
        myLinkList list = new myLinkList();
        list.add(new Node(5));
        list.add(new Node(1));
        list.add(new Node(2));
        list.add(new Node(3));
        list.add(new Node(7));
        list.add(new Node(9));

        list.print();
        list.deleteNodeOpt(4);
        list.print();

    }

}
