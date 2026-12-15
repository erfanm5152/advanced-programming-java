import java.util.ArrayList;
import java.util.Scanner;

/**
 * a class for run the program
 *
 * @author emp81
 * @version 0.1
 */
public class Run {
    /**
     * main method
     *
     * @param args Input Arguments
     */
    public static void main(String[] args) {
        // list for the program
        LinkedList list = new LinkedList();
        // scanner
        Scanner scanner = new Scanner(System.in);
        // ArrayList for statements
        ArrayList<String> statements = new ArrayList<>();
        do {
            statements.add(scanner.nextLine());
        } while (!statements.get(statements.size() - 1).equals("finish"));
        diagnosis(statements, list);
    }

    /**
     * A method for executing commands on a list
     *
     * @param statements ArrayList of commands
     * @param list       List on which commands are executed.
     */
    public static void diagnosis(ArrayList<String> statements, LinkedList list) {
        String temp;
        int number;
        String[] tempArray;
        for (int i = 0; i < statements.size() - 1; i++) {
            temp = statements.get(i);
            if (temp.startsWith("add ")) {
                tempArray = temp.split(" ");
                number = Integer.parseInt(tempArray[tempArray.length - 1]);
                list.add(number);
            } else if (temp.startsWith("addFirst ")) {
                tempArray = temp.split(" ");
                number = Integer.parseInt(tempArray[tempArray.length - 1]);
                list.addFirst(number);
            } else if (temp.startsWith("findMiddle")) {
                list.findMiddle();
            } else if (temp.startsWith("print")) {
                list.print();
            } else if (temp.startsWith("removeIndex ")) {
                tempArray = temp.split(" ");
                number = Integer.parseInt(tempArray[tempArray.length - 1]);
                list.removeIndex(number);
            } else if (temp.startsWith("contains ")) {
                tempArray = temp.split(" ");
                number = Integer.parseInt(tempArray[tempArray.length - 1]);
                list.contains(number);
            } else if (temp.startsWith("removeMiddle")) {
                list.removeMiddle();
            } else {
                System.out.println("This word could not be found.");
            }
        }
    }
}
