import java.util.*;

class Account {
    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(String accountNumber, String holderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public void showBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }
}

public class BankAccountManagement {
    private static HashMap<String, Account> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Bank Account Management ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Balance Check");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> checkBalance();
                case 5 -> {
                    System.out.println("Thank you for banking with us!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Deposit: ");
        double deposit = sc.nextDouble();
        sc.nextLine();

        if (accounts.containsKey(accNum)) {
            System.out.println("Account already exists!");
            return;
        }

        accounts.put(accNum, new Account(accNum, name, deposit));
        System.out.println("Account created successfully!");
    }

    private static void depositMoney() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();
        Account acc = accounts.get(accNum);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Amount to Deposit: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        acc.deposit(amount);
    }

    private static void withdrawMoney() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();
        Account acc = accounts.get(accNum);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Amount to Withdraw: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        acc.withdraw(amount);
    }

    private static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();
        Account acc = accounts.get(accNum);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Account Holder: " + acc.getHolderName());
        acc.showBalance();
    }
}
