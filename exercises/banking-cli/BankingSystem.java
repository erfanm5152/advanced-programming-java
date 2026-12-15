import java.util.ArrayList;
import java.util.Iterator;

/**
 * a class for bank management
 *
 * @author emp81
 * @version 0.1
 */
public class BankingSystem {
    // list of the users of the bank
    private ArrayList<User> users;
    //list of the accounts of the bank
    private ArrayList<Account> accounts;

    /**
     * a constructor for create a banking system
     */
    public BankingSystem() {
        this.users = new ArrayList<>();
        this.accounts = new ArrayList<>();
    }

    /**
     * for register new users
     *
     * @param user new user
     */
    public void register(User user) {
        User temp;
        Iterator<User> itUser = users.iterator();
        while (itUser.hasNext()) {
            temp = itUser.next();
            if (temp.equals(user)) {
                System.out.println("user already exists.");
                return;
            }
        }
        users.add(user);
        System.out.println("user created.");
    }

    /**
     * For user login
     *
     * @param id       id of the user
     * @param password password of the user
     * @return user that logged in or null
     */
    public User login(String id, String password) {
        boolean flag = false;
        Iterator<User> itUser = users.iterator();
        User temp = null;
        while (itUser.hasNext()) {
            temp = itUser.next();
            if (temp.getId().equals(id)) {
                if (temp.getPassword().equalsIgnoreCase(password)) {
                    flag = true;
                    break;
                }
            }
        }
        if (flag) {
            System.out.println("Logged in.");
            return temp;
        } else {
            System.out.println("user doesn't exists or password is incorrect.");
            return null;
        }
    }

    /**
     * add an user to the list of users
     *
     * @param user user that added
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * remove an user from the list
     *
     * @param user user to be removed
     */
    public void removeUser(User user) {
        if (users.contains(user)) {
            users.remove(user);
            System.out.println("User removed.");

        } else {
            System.out.println("User doesn’t exist.");
        }

    }

    public void removeAccountUser(String accountSerial) {
        Iterator<User> itUser = users.iterator();
        Iterator<Account> itAccount;
        User tempUser;
        Account tempAccount;
        while (itUser.hasNext()) {
            tempUser = itUser.next();
            itAccount = tempUser.getAccounts().iterator();
            while (itAccount.hasNext()) {
                tempAccount = itAccount.next();
                if (tempAccount.getSerial().toString().equals(accountSerial)) {
                    itAccount.remove();
                }
            }
        }
    }

    /**
     * overload
     * remove by id
     *
     * @param userId id
     */
    public void removeUser(String userId) {
        Iterator<User> userIterator = users.iterator();

        User temp;
        Account tempAccount;
        while (userIterator.hasNext()) {
            temp = userIterator.next();
            if (temp.getId().equals(userId)) {
                removeAllUserAccount(temp);
                userIterator.remove();
                System.out.println("User removed.");
                return;
            }
        }
        System.out.println("User doesn’t exist.");
    }

    /**
     * remove all user accounts
     *
     * @param user user
     */
    public void removeAllUserAccount(User user) {
        for (Account temp : user.getAccounts()) {
            removeAccount(temp);
        }
    }

    /**
     * for display users
     */
    public void displayUsers() {
        int i = 1;
        for (User temp : users) {
            System.out.print("User " + i + ": ");
            temp.printUserData();
            i++;
        }
    }

    /**
     * add an account to the list
     *
     * @param account account to be added
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * remove an account from the list
     *
     * @param account account to be removed
     */
    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    /**
     * overload
     * remove account by account serial
     *
     * @param accountSerial account serial
     */
    public void removeAccount(String accountSerial) {
        Iterator<Account> accountIterator = accounts.iterator();
        Account temp;
        while (accountIterator.hasNext()) {
            temp = accountIterator.next();
            if (temp.getSerial().toString().equals(accountSerial)) {
                accountIterator.remove();
                System.out.println("Account removed.");
                return;
            }
        }
        System.out.println("Account doesn't exist.");
    }

    /**
     * for display accounts
     */
    public void displayAccounts() {
        int i = 1;
        for (Account temp : accounts) {
            System.out.println("Account " + i + ": " + temp.getSerial() + ", " + temp.getType() + ", " + temp.getBalance());
            i++;
        }
    }

    /**
     * find an account
     *
     * @param serial serial of the account
     * @return founded account
     */
    public Account findAccount(String serial) {
        Iterator<Account> accountIterator = accounts.iterator();
        Account temp = null;
        while (accountIterator.hasNext()) {
            temp = accountIterator.next();
            if (temp.getSerial().toString().equals(serial)) {
                return temp;
            }
        }
        return null;
    }

    /**
     * get the list of the users of the bank
     *
     * @return the list of the users of the bank
     */
    public ArrayList<User> getUsers() {
        return users;
    }

    /**
     * set the list of the users of the bank
     *
     * @param users the list of the users of the bank
     */
    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }

    /**
     * get the list of the accounts of the bank
     *
     * @return the list of the accounts of the bank
     */
    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    /**
     * set the list of the accounts of the bank
     *
     * @param accounts the list of the accounts of the bank
     */
    public void setAccounts(ArrayList<Account> accounts) {
        this.accounts = accounts;
    }
}
