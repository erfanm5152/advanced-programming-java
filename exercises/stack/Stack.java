/**
 * a class for stack implementation
 * @author emp81
 * @version 0.1
 */
public class Stack {
    //array of nodes for save nodes
    private Node[] data;

    /**
     * a constructor for new stack
     */
    public Stack(){
        //stack size=100
        data=new Node[100];
    }

    /**
     * push node to the end of stack
     * @param node node that pushed
     */
    public void push(Node node){
        for (int i = 0; i <data.length ; i++) {
            if (data[i]==null){
                data[i]=node;
                break;
            }
        }
    }

    /**
     * pop the last node from the stack
     */
    public void pop(){
        for (int i = data.length-1; i>=0 ; i--) {
            if (data[i]!=null){
                data[i]=null;
                break;
            }
        }
    }

    /**
     * peek the last node of Stack
     * @return the last node or null
     */
    public Node peek(){
        for (int i = data.length-1; i >=0 ; i--) {
            if (data[i]!=null){
                return data[i];
            }
        }
        return null;
    }

    /**
     * How to empty the stack
     * @return a boolean value
     */
    public boolean isEmpty(){
        if (peek()==null){
            return true;//empty
        }
        else {
            return false;
        }
    }

    /**
     * How to fill the stack
     * @return s boolean value
     */
    public boolean isFull(){
        if (data[data.length-1]!=null){
            return true;
        }
        else{
            return false;
        }
    }

    /**
     *
     * @return the size of the stack
     */
    public int size(){
        int size=0;
        for (int i = 0; i <data.length ; i++) {
            if (data[i]==null){
                break;
            }
            size++;
        }
        return size;
    }

    /**
     * print nodes of the stack
     */
    public void print(){
        for (int i = 0; i < data.length ; i++) {
            if (data[i]==null){
                break;
            }
            else {
                System.out.print(data[i].getData()+" ");
            }
        }
        System.out.println();
    }
}
