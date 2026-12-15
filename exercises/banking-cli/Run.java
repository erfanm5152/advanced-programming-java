import java.util.Scanner;

public class Run {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user;
        Account account;
        BankingSystem bankingSystem = new BankingSystem();
        String firstName, lastName, id, password;
        int choice, amount;
        while (true) {
            show();//first menu
            choice = scanner.nextInt();
            switch (choice) {
                case 1://Sign up
                    System.out.println("Input:( type back for back to menu )");
                    System.out.print("first name: ");
                    firstName = scanner.next();
                    if (firstName.equalsIgnoreCase("back")) {
                        break;
                    }
                    System.out.print("last name: ");
                    lastName = scanner.next();
                    if (lastName.equalsIgnoreCase("back")) {
                        break;
                    }
                    System.out.print("ID: ");
                    id = scanner.next();
                    if (id.equalsIgnoreCase("back")) {
                        break;
                    }
                    System.out.print("password: ");
                    password = scanner.next();
                    if (password.equalsIgnoreCase("back")) {
                        break;
                    }
                    user = new User(firstName, lastName, id, password);
                    bankingSystem.register(user);
                    break;
                case 2://Log in
                    System.out.println("Input:(type back to back)");
                    System.out.print("ID: ");
                    id = scanner.next();
                    if (id.equalsIgnoreCase("back")) {
                        break;
                    }
                    System.out.print("Password: ");
                    password = scanner.next();
                    if (password.equalsIgnoreCase("back")) {
                        break;
                    }
                    user = bankingSystem.login(id, password);
                    if (user == null) {
                        break;
                    }
                    outer2:
                    while (true) {
                        show2();//The second menu
                        choice = scanner.nextInt();
                        switch (choice) {
                            case 1://Existing accounts
                                System.out.println("Choose from list of accounts:(chose out of index account to back)");
                                account = user.choseAccount();
                                if (account == null) {
                                    break;
                                }
                                System.out.println("Logged into account.");
                                outer1:
                                while (true) {
                                    show21();
                                    choice = scanner.nextInt();
                                    switch (choice) {
                                        case 1://WithDrawal
                                            System.out.print("amount: ");
                                            amount = scanner.nextInt();
                                            user.withdrawal(account, amount);
                                            break;
                                        case 2://Deposit
                                            System.out.print("amount: ");
                                            amount = scanner.nextInt();
                                            user.deposit(account, amount);
                                            break;
                                        case 3://Transfer
                                            Account destAccount;
                                            String serial;
                                            System.out.println("dest account serial: ");
                                            serial = scanner.next();
                                            System.out.println("amount: ");
                                            amount = scanner.nextInt();
                                            destAccount = bankingSystem.findAccount(serial);
                                            user.transfer(account, destAccount, amount);
                                            break;
                                        case 4://Check balance
                                            user.checkBalance(account);
                                            break;
                                        case 5://Transactions list
                                            System.out.println("account transactions: ");
                                            account.printTransactions();
                                            break;
                                        case 6://Back
                                            break outer1;
                                    }
                                }
                                break;
                            case 2://Add new account
                                String type;
                                System.out.print("init amount: ");
                                amount = scanner.nextInt();
                                System.out.println("( type back to back )");
                                System.out.print("type:");
                                type = scanner.next();
                                if (type.equalsIgnoreCase("back")) {
                                    break;
                                }
                                account = new Account(user.getId(), user.getFirstName(), user.getLastName(), type, amount);
                                System.out.println("New account opened.");
                                user.addAccount(account);
                                bankingSystem.addAccount(account);
                                break;
                            case 3://Log out
                                break outer2;
                        }
                    }
                    break;
                case 3://System Admin
                    String demoAdminPassword = System.getenv("AP_DEMO_ADMIN_PASSWORD");
                    if (demoAdminPassword == null || demoAdminPassword.isBlank()) {
                        System.out.println("Set AP_DEMO_ADMIN_PASSWORD to use the demo admin menu.");
                        break;
                    }
                    String adminUser;
                    String adminPassword;
                    System.out.println("(type back to back)");
                    System.out.print("username: ");
                    adminUser = scanner.next();
                    if (adminUser.equalsIgnoreCase("back")) {
                        break;
                    }
                    System.out.print("password: ");
                    adminPassword = scanner.next();
                    if (adminPassword.equalsIgnoreCase("back")) {
                        break;
                    }
                    if (adminUser.equals("sysadmin") && adminPassword.equals(demoAdminPassword)) {
                        System.out.println("Logged in as sysadmin.");
                        outer:
                        while (true) {
                            show3();
                            choice = scanner.nextInt();
                            switch (choice) {
                                case 1://display users
                                    bankingSystem.displayUsers();
                                    break;
                                case 2://display accounts
                                    bankingSystem.displayAccounts();
                                    break;
                                case 3://remove user
                                    System.out.print("User ID: ");
                                    id = scanner.next();
                                    bankingSystem.removeUser(id);
                                    break;
                                case 4://remove account
                                    String accountSerial;
                                    System.out.print("Account serial: ");
                                    accountSerial = scanner.next();
                                    bankingSystem.removeAccountUser(accountSerial);
                                    bankingSystem.removeAccount(accountSerial);
                                    break;
                                case 5://back
                                    break outer;
                            }
                        }
                    } else {
                        System.out.println("Username or password is incorrect.");
                    }
                    break;
                case 4://exit
                    return;
            }
        }
    }

    public static void show() {
        System.out.println("1.Sign up\n2.Log in\n3.System Admin\n4.Exit");
    }

    public static void show3() {
        System.out.println("1.display users\n" +
                "2.display accounts\n" +
                "3.remove user\n" +
                "4.remove account\n" +
                "5.back");
    }

    public static void show2() {
        System.out.println("1.Existing accounts\n2.Add new account\n3.Log out");
    }

    public static void show21() {
        System.out.println("1.WithDrawal\n" +
                "2.Deposit\n" +
                "3.Transfer\n" +
                "4.Check balance\n" +
                "5.Transactions list\n" +
                "6.Back");
    }

}
