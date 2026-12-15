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
    /**
     * a method for get nodes of linked list with index
     *
     * @param n index
     * @return node
     */
    public Node get(int n) {
        Node curr = head;
        int i = 0;
        while (curr != null) {
            if (i == n) {
                return curr;
            }
            i++;
            curr = curr.getNext();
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
            while (curr.getNext() != null) {
                curr = curr.getNext();
            }
            curr.setNext( new Node(num));
        }
    }

    /**
     * add node to the end of list
     * @param node node
     */
    public void add(Node node){
        Node curr=head;
        if (curr==null){
            head=node;
        }else{
            while(curr.getNext()!=null){
                curr=curr.getNext();
            }
            curr.setNext(node);
            curr.getNext().setNext(null);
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
            curr = curr.getNext();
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
            System.out.print(curr.getData() + " ");
            curr = curr.getNext();
        }
        System.out.println();
    }

    /**
     * for remove all members of linked list
     */
    public void removeAll(){
        head=null;
    }
}
