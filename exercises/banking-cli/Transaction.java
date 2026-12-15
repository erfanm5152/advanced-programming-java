import java.util.Date;

/**
 * An immutable class for transactions
 *
 * @author emp81
 * @version 0.1
 */
public class Transaction {
    //amount of transaction
    private int amount;
    //date of transaction
    private Date date;

    /**
     * a constructor for create new transaction by amount
     *
     * @param amount amount of transaction
     */
    public Transaction(int amount) {
        this.amount = amount;
        this.date = new Date();
    }

    /**
     * a method for print information of transaction
     */
    public void print() {
        System.out.println(" amount: " + amount + "   |   " + "date: " + date.toString());
    }

    /**
     * get amount of transaction
     *
     * @return amount of transaction
     */
    public int getAmount() {
        return amount;
    }

    /**
     * get date of transaction
     *
     * @return date of transaction
     */
    public Date getDate() {
        return date;
    }
}
