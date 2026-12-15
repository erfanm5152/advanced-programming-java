import java.util.ArrayList;
import java.util.UUID;

/**
 * A class for bank accounts
 *
 * @author emp81
 * @version 0.1
 */
public class Account {
    //UUID of account
    private UUID serial;
    // id of account holder
    private String id;
    //name & last name of the account holder
    private String firstName;
    private String lastName;
    // type of account
    private String type;//a,b,c,d
    // Balance of account
    private int balance;
    //list of transactions of account
    private ArrayList<Transaction> transactions;

    /**
     * a constructor for create new account
     *
     * @param id        id of account holder
     * @param firstName first name of account holder
     * @param lastName  last name of account holder
     * @param type      type of account
     * @param balance   balance of account
     */
    public Account(String id, String firstName, String lastName, String type, int balance) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.type = type;
        this.balance = balance;
        this.serial = UUID.randomUUID();
        this.transactions = new ArrayList<>();
    }

    /**
     * update balance of account
     *
     * @param amount amount of account balance change
     */
    public void updateBalance(int amount) {
        this.balance += amount;
    }

    /**
     * add transaction to list of transactions of account
     *
     * @param transaction transaction that is added to the list
     */
    public void addTransaction(Transaction transaction) {
        updateBalance(transaction.getAmount());
        this.transactions.add(transaction);
    }

    /**
     * print transactions of account
     */
    public void printTransactions() {
        int i = 1;
        for (Transaction instance : this.transactions) {
            System.out.print(i + ")");
            instance.print();
            i++;
        }
        System.out.println("==============================");
    }

    /**
     * print information of account
     */
    public void printAccountData() {
        System.out.println("UUID serial: " + serial);
        System.out.println("first name & last name: " + firstName + " " + lastName + " | " + "ID: " + id);
        System.out.println("account type: " + type + "   |   " + "balance: " + balance);
        System.out.println("transactions:");
        printTransactions();
    }

    /**
     * get UUID of account
     *
     * @return UUID of account
     */
    public UUID getSerial() {
        return serial;
    }

    /**
     * set UUID of account
     *
     * @param serial UUID
     */
    public void setSerial(UUID serial) {
        this.serial = serial;
    }

    /**
     * get id of account
     *
     * @return id of account
     */
    public String getId() {
        return id;
    }

    /**
     * set id of account
     *
     * @param id id that wants set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * get first name of account holder
     *
     * @return first name of account holder
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * set first name of account holder
     *
     * @param firstName first name of account holder
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * get last name of account holder
     *
     * @return last name of account holder
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * set last name of account holder
     *
     * @param lastName last name of account holder
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * get type of account
     *
     * @return type of account
     */
    public String getType() {
        return type;
    }

    /**
     * set type of account
     *
     * @param type type of account
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * get the balance of account
     *
     * @return the balance of account
     */
    public int getBalance() {
        return balance;
    }

    /**
     * set the balance of account
     *
     * @param balance the balance of account
     */
    public void setBalance(int balance) {
        this.balance = balance;
    }

    /**
     * get the list of transactions of account
     *
     * @return the list of transactions of account
     */
    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    /**
     * set the list of transactions of account
     *
     * @param transactions the list of transactions of account
     */
    public void setTransactions(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }
}
