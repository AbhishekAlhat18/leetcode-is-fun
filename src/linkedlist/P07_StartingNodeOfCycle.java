package linkedlist;

import java.util.LinkedHashSet;
import java.util.Set;

public class P07_StartingNodeOfCycle {

    static class Node{
        int val;
        Node next;

        public Node(int val,Node next){
            this.val  = val;
            this.next = next;
        }

        public Node(int val){
            this.val = val;
        }
    }

    private static class MyLinkedList{

        Node head;

        public void add(Node node){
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

        public void print(){
            if(this.head == null){
                System.out.println("List is empty");
            }

            Node temp  = this.head;
            while(temp != null){
                System.out.print(temp.val +"->");
                temp= temp.next;
            }
            System.out.print("null");
            System.out.println();
        }



        //BruteForeApproach
        //TC  =
        public Node startNodeOfCycle(){

            Set<Node> nodeSet = new LinkedHashSet<>();   //SC: O(n)

            Node temp = this.head;
            while(temp != null){                   // TC: O(n)
                if (nodeSet.contains(temp)){       // TC: O(1)
                    return temp;
                }

                nodeSet.add(temp);         //TC: (1)

                temp = temp.next;

            }
            System.out.println(nodeSet);
            System.out.println("No Cycle in List");
            return temp;
        }


        //Optimal approach;
        public Node StartNodeOfCycleOpt(){

            if (head == null){
                System.out.println("List is empty");
                return null;
            }

            Node slow  = this.head;
            Node fast =  this.head;

            while(fast != null && fast.next != null){

                slow = slow.next;

                fast = fast.next.next;


                if (slow == fast){

                    System.out.println(slow.val); //node at which both slow and fast meet

                    slow = this.head;

                    while (slow!=fast){
                        slow =slow.next;
                        fast = fast.next;
                    }

                    return slow;
                }


            }

            System.out.println("No Cycle in List");
            return null;   //fast.next
        }


        //Optimal Approach
        //TC: O(2n) ~ O(n)
        public int lengthOfLoop(Node head){

            Node slow  = head;
            Node fast  = head;
            int length  = 0;
            while(fast != null && fast.next != null ){    //O(n)
                slow = slow.next;
                fast = fast.next.next;

                if(slow == fast){

                    Node current  = slow.next;
                    length++;
                    while(current != slow){
                        current = current.next;
                        length++;
                    }
                return length;
                }
            }
            System.out.println("No Loop detected");
            return length;


        }
    }


    public static void main(String[] args) {
//        Node node1  = new Node(99);   //head Node
//        Node node2  = new Node(98);
//        Node node3 =  new Node(97);
//        Node node4 =  new Node(75,node2);
//
//        MyLinkedList list = new MyLinkedList();
//        list.add(node1);
//        list.add(node2);
//        list.add(node3);
//        list.add(node4);

        MyLinkedList list3   = new MyLinkedList();

        Node headNode = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(13);
        Node node4 = new Node(4);
        Node node5 = new Node (15);
        Node node6 = new Node (6);
        Node node7 = new Node (7);
        Node node8 = new Node (8);
        Node node9 = new Node (9,node3);
//        Node node10 = new Node (22,node3);  //create cycle

        list3.add(headNode);
        list3.add(node2);
        list3.add(node3);
        list3.add(node4);
        list3.add(node5);
        list3.add(node6);
        list3.add(node7);
        list3.add(node8);
        list3.add(node9);
        //list3.add(node10);



        //list.print();

//        Node startOfNode = list.StartNodeOfCycleOpt();
//
//        Integer val =  startOfNode != null ? startOfNode.val : null;  //If no cycle exist null will be returned
//
//        System.out.println(val);
//
          int length = list3.lengthOfLoop(headNode);
          System.out.println(length);


    }
}



//Explanation

/*
* Absolutely! Let’s dive into **how to detect the starting node of a cycle** in a linked list. This builds on the **Tortoise and Hare (Floyd's Cycle Detection Algorithm)** we just discussed, but with an extra step to find the start of the cycle.

---

### The Problem: Find the Start of the Cycle
Once we’ve detected that a cycle exists in the linked list, we need to find the **node where the cycle begins**. For example:

```
1 -> 2 -> 3 -> 4
     ^         |
     |_________|
```

Here, the cycle starts at node `2`. We need to return this node.

---

### Intuitive Approach: Why Does It Work?
The key insight comes from understanding the relationship between the `slow` and `fast` pointers when they meet inside the cycle.

1. **When They Meet**:
   - Let’s say the `slow` pointer has moved `x` steps.
   - The `fast` pointer has moved `2x` steps (since it moves twice as fast).
   - When they meet, the `fast` pointer has effectively "lapped" the `slow` pointer inside the cycle.

2. **The Magic Formula**:
   - The distance from the **head of the list** to the **start of the cycle** is equal to the distance from the **meeting point** to the **start of the cycle**.
   - This is a mathematical property of the algorithm. You don’t need to derive it, but understanding it helps you remember the solution.

---

### Step-by-Step Logic:
1. **Detect the Cycle**:
   - Use the Tortoise and Hare algorithm to find the meeting point of `slow` and `fast`.

2. **Reset One Pointer**:
   - Once they meet, reset one of the pointers (e.g., `slow`) to the head of the list.

3. **Move Both Pointers at the Same Speed**:
   - Move both `slow` and `fast` one step at a time.
   - The node where they meet again is the **start of the cycle**.

---

### Why Does This Work?
- Let’s say:
  - The distance from the **head** to the **start of the cycle** is `A`.
  - The distance from the **start of the cycle** to the **meeting point** is `B`.
  - The distance from the **meeting point** back to the **start of the cycle** is `C`.

- When `slow` and `fast` meet:
  - `slow` has traveled `A + B`.
  - `fast` has traveled `A + B + C + B` (since it loops around the cycle).

- Since `fast` moves twice as fast as `slow`:
  ```
  2(A + B) = A + B + C + B
  ```
  Simplifying:
  ```
  2A + 2B = A + 2B + C
  ```
  ```
  A = C
  ```

- This means the distance from the **head** to the **start of the cycle** (`A`) is equal to the distance from the **meeting point** to the **start of the cycle** (`C`).

---

### Step-by-Step Code

Here’s how you can implement this in code:

```python
class ListNode:
    def __init__(self, value=0, next=None):
        self.value = value
        self.next = next

def detectCycleStart(head):
    # Step 1: Detect the cycle using Tortoise and Hare
    slow = head
    fast = head
    has_cycle = False

    while fast and fast.next:
        slow = slow.next          # Move slow one step
        fast = fast.next.next     # Move fast two steps

        if slow == fast:          # They meet, cycle exists
            has_cycle = True
            break

    if not has_cycle:
        return None  # No cycle, return None

    # Step 2: Reset slow to head, keep fast at meeting point
    slow = head

    # Step 3: Move both pointers one step at a time
    while slow != fast:
        slow = slow.next
        fast = fast.next

    # When they meet, that's the start of the cycle
    return slow
```

---

### Example Walkthrough

Let’s use the same linked list:

```
1 -> 2 -> 3 -> 4
     ^         |
     |_________|
```

1. **Detect the Cycle**:
   - `slow` starts at 1, `fast` starts at 1.
   - After 1st iteration: `slow` at 2, `fast` at 3.
   - After 2nd iteration: `slow` at 3, `fast` at 3.
   - They meet at node 3.

2. **Reset `slow` to Head**:
   - `slow` is reset to 1, `fast` stays at 3.

3. **Move Both Pointers One Step at a Time**:
   - `slow` moves to 2, `fast` moves to 4.
   - `slow` moves to 3, `fast` moves to 2.
   - `slow` moves to 4, `fast` moves to 3.
   - `slow` moves to 2, `fast` moves to 4.
   - They meet at node 2, which is the start of the cycle.

---

### Key Points to Remember:
1. **Detect the Cycle First**:
   - Use the Tortoise and Hare algorithm to find the meeting point.

2. **Reset One Pointer**:
   - Reset `slow` to the head of the list.

3. **Move Both Pointers at the Same Speed**:
   - The node where they meet is the start of the cycle.

4. **Why It Works**:
   - The distance from the head to the start of the cycle (`A`) is equal to the distance from the meeting point to the start of the cycle (`C`).

---

### Final Thoughts
This approach is efficient with a time complexity of **O(n)** and space complexity of **O(1)**. By understanding the logic behind the two pointers and the relationship between the distances, you can easily find the start of the cycle in any linked list!

Remember: **Reset and meet again!** 🔄



* */