import java.util.Scanner;

public class Run {
    public static void main(String[] args) {
        // create stack & linkedList & scanner
        // stack size= 100
        Stack stack=new Stack();
        LinkedList list=new LinkedList();
        Scanner scanner=new Scanner(System.in);

        String temp;
        temp=scanner.nextLine();
        String[] tempArray=temp.split(" ");

        //Input preparation
        int[] data= stringArrayToIntArray(tempArray);
        //linkedList preparation
        createLinkedList(list,data);
        //push nodes to the stack
        pushToStack(stack,list);
        //reverse the linked list
        reverse(stack,list);
        //print the linkedList
        list.print();
    }

    /**\
     * convert string Array To Int Array
     * @param strings stringArray that converted
     * @return intArray
     */
    public static int[] stringArrayToIntArray(String[] strings){
        int[] temp=new int[strings.length];
        for (int i = 0; i < strings.length ; i++) {
            temp[i]=Integer.parseInt(strings[i]);
        }
        return temp;
    }

    /**
     * create linked List
     * @param list list that create
     * @param data data of the list
     */
    public static void createLinkedList(LinkedList list,int[] data ){
        for (int i = 0; i < data.length ; i++) {
            list.add(data[i]);
        }
    }

    /**
     * push nodes to the stack
     * @param stack stack
     * @param list linked list
     */
    public static void pushToStack(Stack stack,LinkedList list){
        for (int i = 0; i < list.size() ; i++) {
            stack.push(list.get(i));
        }
    }

    /**
     * reverse the linkedList by Stack
     * @param stack stack
     * @param list linkedList
     */
    public static void reverse(Stack stack,LinkedList list){
        list.removeAll();
        int stackSize=stack.size();
        for (int i = 0; i <stackSize ; i++) {
            list.add(stack.peek());
            stack.pop();
        }
    }
}
