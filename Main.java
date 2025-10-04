import java.util.Scanner;

class BankAccount {
    private int accountNumber;
    private double balance;
    private String holderName;
    private int pin;

    public BankAccount(int accountNumber, String holderName, double balance, int pin) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.pin = pin;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance(int pinEntered) {
        if (this.pin == pinEntered) {
            return balance;
        } else {
            System.out.println("Invalid PIN! Cannot access balance.");
            return -1;
        }
    }

    public void deposit(double amount, int pinEntered) {
        if (this.pin == pinEntered) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: " + amount);
            } else {
                System.out.println("Invalid deposit amount!");
            }
        } else {
            System.out.println("Invalid PIN! Deposit failed.");
        }
    }

    public void withdraw(double amount, int pinEntered) {
        if (this.pin == pinEntered) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: " + amount);
            } else {
                System.out.println("Insufficient balance or invalid amount!");
            }
        } else {
            System.out.println("Invalid PIN! Withdrawal failed.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount(12345, "Ankit Gupta", 5000.0, 1234);

        System.out.println("Account created for " + acc.getHolderName());

        System.out.print("Enter PIN to deposit: ");
        int pin = sc.nextInt();
        acc.deposit(2000, pin);

        System.out.print("Enter PIN to withdraw: ");
        pin = sc.nextInt();
        acc.withdraw(1500, pin);

        System.out.print("Enter PIN to check balance: ");
        pin = sc.nextInt();
        double bal = acc.getBalance(pin);
        if (bal != -1) {
            System.out.println("Current Balance: " + bal);
        }

        sc.close();
    }
}
