import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

/**
 * a class for users of the bank
 *
 * @author emp81
 * @version 0.1
 */
public class User {
    //firsName of the user
    private String firstName;
    //lastName of the user
    private String lastName;
    //id of the user
    private final String id;
    //password of the user
    private String password;
    //list of accounts of the user
    private ArrayList<Account> accounts;

    /**
     * a constructor for create new user
     *
     * @param firstName first name of the user
     * @param lastName  last name of the user
     * @param id        id of the user
     * @param password  password of the user
     */
    public User(String firstName, String lastName, String id, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.password = password;
        accounts = new ArrayList<>();
    }

    /**
     * add an account to the list of accounts of the user
     *
     * @param account Account to be added
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * remove an account from the list of accounts of the user
     *
     * @param account account to be removed
     */
    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    /**
     * Deposit money to an account
     *
     * @param account The account to which the money is deposited.
     * @param amount  The amount that is deposited.
     */
    public void deposit(Account account, int amount) {
//        if (!accounts.contains(account)){
//            System.out.println("This account is not for this user.");
//            return;
//        }
        Transaction temp = new Transaction(amount);
        account.addTransaction(temp);
        System.out.println("Completed.");
    }

    /**
     * Withdraw funds from an account.
     *
     * @param account The account from which the money is withdrawn.
     * @param amount  The amount that is harvested.
     */
    public void withdrawal(Account account, int amount) {
        if (!accounts.contains(account)) {
            System.out.println("This account is not for this user.");
            return;
        }
        if (amount > account.getBalance()) {
            System.out.println("Not enough money.");
            return;
        }
        Transaction temp = new Transaction(-amount);
        account.addTransaction(temp);
        System.out.println("Completed.");
    }

    /**
     * Money transfer
     *
     * @param srcAccount  source account
     * @param destAccount dest account
     * @param amount      amount of transfer
     */
    public void transfer(Account srcAccount, Account destAccount, int amount) {
        if (!accounts.contains(srcAccount)) {
            System.out.println("This account is not for this user.");
            return;
        }
        if (amount > srcAccount.getBalance() || destAccount == null) {
            System.out.println("Destination account doesn’t exist or there is not enough money\n" +
                    "in your account.");
            return;
        }
        System.out.print("depsit ");
        deposit(destAccount, amount);
        System.out.print("withdrawal ");
        withdrawal(srcAccount, amount);
        System.out.println("==> transfer Completed.");
    }

    /**
     * check balance of an account
     *
     * @param account The desired account
     */
    public void checkBalance(Account account) {
        if (accounts.contains(account))
            System.out.println("Balance: " + account.getBalance());
        else
            System.out.println("This account is not for this user.");
    }

    /**
     * print user data
     */
    public void printUserData() {
        System.out.println(firstName + " " + lastName + " " + id);
    }

    /**
     * To compare users
     *
     * @param o The second object
     * @return true or false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, id, password, accounts);
    }

    /**
     * chose from available accounts
     *
     * @return accounts
     */
    public Account choseAccount() {
        int i = 1;
        int choice;
        Scanner scanner = new Scanner(System.in);
        for (Account temp : accounts) {
            System.out.println("Account " + i + ": " + temp.getSerial() + ", " +
                    temp.getFirstName() + " " + temp.getLastName() + ", " +
                    temp.getBalance());
            i++;
        }
        choice = scanner.nextInt() - 1;
        if (choice >= accounts.size() || accounts.size() == 0)
            return null;
        else
            return accounts.get(choice);
    }

    /**
     * get first name of the user
     *
     * @return first name of the user
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * set first name of the user
     *
     * @param firstName first name of the user
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * get last name of the user
     *
     * @return last name of the user
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * set last name of the user
     *
     * @param lastName last name of the user
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * get id of the user
     *
     * @return id of the user
     */
    public String getId() {
        return id;
    }

    /**
     * get password of the user
     *
     * @return password of the user
     */
    public String getPassword() {
        return password;
    }

    /**
     * set password of the user
     *
     * @param password password of the user
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * get list of accounts of the user
     *
     * @return list of accounts of the user
     */
    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    /**
     * set list of accounts of the user
     *
     * @param accounts list of accounts of the user
     */
    public void setAccounts(ArrayList<Account> accounts) {
        this.accounts = accounts;
    }
}
