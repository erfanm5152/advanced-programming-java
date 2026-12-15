/**
 * a class for simple Linkedlist
 *
 * @author emp81
 * @version 0.1
 */
public class LinkedList {
    //head Node for linked list
    private Node head;

    /**
     * a constructor for Linked list class
     */
    public LinkedList() {
        this.head = null;
    }
    //node class

    /**
     * a class for nodes of linked list
     */
    class Node {
        //data of node
        private int data;
        //pointe to next node
        private Node next;

        /**
         * a constructor for node class
         *
         * @param num the amount of node
         */
        Node(int num) {
            data = num;
            next = null;
        }
    }

    /**
     * a method for find Middle of Linked list
     */
    public void findMiddle() {
        if (size() == 0) {
            System.out.println(-1);
            return;
        }
        if (size() % 2 == 1) {
            System.out.println(get(size() / 2).data);
        } else {
            System.out.println(get((size() / 2) - 1).data);
        }
    }

    /**
     * a method for get nodes of linked list with index
     *
     * @param n index
     * @return
     */
    public Node get(int n) {
        Node curr = head;
        int i = 0;
        while (curr != null) {
            if (i == n) {
                return curr;
            }
            i++;
            curr = curr.next;
        }
        return null;
    }

    /**
     * a method for add node to end of linked list
     *
     * @param num the amount of new  node
     */
    public void add(int num) {
        Node curr = head;
        if (curr == null) {
            head = new Node(num);
        } else {
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = new Node(num);
        }
    }

    /**
     * a method for add node to first of linked list
     *
     * @param num the amount of new  node
     */
    public void addFirst(int num) {
        if (size() == 0) {
            add(num);
            return;
        } else {
            int[] temp = new int[size()];
            Node curr = head;
            for (int i = 0; i < size(); i++) {
                temp[i] = curr.data;
                curr = curr.next;
            }
            add(-22);
            curr = head.next;
            head.data = num;
            int counter = 0;
            while (curr != null) {
                curr.data = temp[counter];
                curr = curr.next;
                counter++;
            }
        }
    }

    /**
     * a method to get the size of linked list
     *
     * @return size of linked list
     */
    public int size() {
        int i = 0;
        Node curr = head;
        while (curr != null) {
            curr = curr.next;
            i++;
        }
        return i;
    }

    /**
     * a method for print Linked list
     */
    public void print() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    /**
     * a method for delete middle node
     */
    public void removeMiddle() {
        if (size() == 0) {
            return;
        } else {
            if (size() % 2 == 1) {
                removeIndex(size() / 2);
            } else {
                removeIndex((size() / 2) - 1);
            }
        }
    }

    /**
     * a method for delete nodes with index
     *
     * @param index The index of the node that wants to be cleared.
     */
    public void removeIndex(int index) {
        if (index >= size() || size() == 0) {
            return;
        }
        Node curr1 = head;
        Node curr2 = head.next;
        if (index == 0) {
            head = head.next;
        } else {
            for (int i = 0; i < index - 1; i++) {
                curr1 = curr1.next;
                curr2 = curr2.next;
            }
            curr1.next = curr2.next;
        }
    }

    /**
     * a method to see if the linked list contains a node
     *
     * @param num data of node
     */
    public void contains(int num) {
        Node curr = head;
        int counter = 0;
        while (curr != null) {
            if (curr.data == num) {
                System.out.println(counter);
                return;
            }
            curr = curr.next;
            counter++;
        }
        System.out.println(-1);
    }
}
