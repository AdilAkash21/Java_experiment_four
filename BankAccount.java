import java.util.Scanner;

public class BankAccount {
    // Fields
    private String id;
    private String ownerName;
    private double balance;

    // Constructor
    public BankAccount(String id, String ownerName, double balance) {
        this.id = id;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Withdrawal failed. Current Balance: " + balance);
        }
    }

    // Print account info
    public void printInfo() {
        System.out.println("Account ID: " + id);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Balance: " + balance);
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create account with initial balance 1000
        BankAccount account = new BankAccount("A101", "Adil", 1000);

        System.out.println("----- Initial Info -----");
        account.printInfo();

        // Interactive loop
        while (true) {
            System.out.println("\nChoose an action: 1) Deposit  2) Withdraw  3) Print Info  4) Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter deposit amount: ");
                double amount = sc.nextDouble();
                account.deposit(amount);
            } else if (choice == 2) {
                System.out.print("Enter withdrawal amount: ");
                double amount = sc.nextDouble();
                account.withdraw(amount);
            } else if (choice == 3) {
                account.printInfo();
            } else if (choice == 4) {
                System.out.println("Exiting... Final Balance:");
                account.printInfo();
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}