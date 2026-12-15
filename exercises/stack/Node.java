/**
 * a class for nodes of linked list
 */
public class Node {
    //data of node
    private int data;
    //pointer to next node
    private Node next;

    /**
     * a constructor for node class
     *
     * @param num the amount of node
     */
    public Node(int num) {
        data = num;
        next = null;
    }

    /**
     * get data of the node
     * @return data of the node
     */
    public int getData() {
        return data;
    }

    /**
     * set data of the node
     * @param data data of the node
     */
    public void setData(int data) {
        this.data = data;
    }

    /**
     * get the next node
     * @return the next node
     */
    public Node getNext() {
        return next;
    }

    /**
     * set the next node
     * @param next next node
     */
    public void setNext(Node next) {
        this.next = next;
    }
}