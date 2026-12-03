package transaction;

public class Account {
    private int accountnumber;
    private double balance;

    public Account(int accno, double bal) {
        accountnumber = accno;
        balance = bal;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount");
        }
    }

    public int getaccountnumber() {
        return accountnumber;
    }

    public double getbalance() {
        return balance;
    }
}
