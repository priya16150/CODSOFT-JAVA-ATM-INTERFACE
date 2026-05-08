import java.util.Scanner;
class BankAccount {
    private double balance;
    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Invalid initial balance. Setting balance to 0.");
        }
    }
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public double getBalance() {
        return balance;
    }
}

class ATM {
    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            displayMenu();
            choice = readIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    withdraw();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }
            System.out.println(); // blank line for readability
        } while (choice != 4);
    }

    private void displayMenu() {
        System.out.println("===== ATM Menu =====");
        System.out.println("1. Withdraw");
        System.out.println("2. Deposit");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
    }
    private void withdraw() {
        double amount = readPositiveDouble("Enter amount to withdraw: ");
        if (amount < 0) {
            return; 
        }
        boolean success = account.withdraw(amount);
        if (success) {
            System.out.printf("Success! Withdrew %.2f. New balance: %.2f%n",
                    amount, account.getBalance());
        } else {
            if (amount == 0) {
                System.out.println("Withdrawal amount must be greater than zero.");
            } else {
                System.out.printf("Insufficient balance. Available: %.2f%n",
                        account.getBalance());
            }
        }
    }

    private void deposit() {
        double amount = readPositiveDouble("Enter amount to deposit: ");
        if (amount < 0) {
            return;
        }
        boolean success = account.deposit(amount);
        if (success) {
            System.out.printf("Success! Deposited %.2f. New balance: %.2f%n",
                    amount, account.getBalance());
        } else {
            System.out.println("Deposit amount must be greater than zero.");
        }
    }

    private void checkBalance() {
        System.out.printf("Your current balance is: %.2f%n", account.getBalance());
    }

    private int readIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next(); 
        }
        int value = scanner.nextInt();
        scanner.nextLine(); 
        return value;
    }

    private double readPositiveDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid amount. Please enter a numeric value: ");
            scanner.next();
        }
        double amount = scanner.nextDouble();
        scanner.nextLine(); 
        if (amount < 0) {
            System.out.println("Amount cannot be negative.");
            return -1;
        }
        return amount;
    }
}
public class ATMConsole {
    public static void main(String[] args) {
        BankAccount userAccount = new BankAccount(1000.00);
        ATM atm = new ATM(userAccount);
        atm.start();
    }
}