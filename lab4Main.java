import java.util.Scanner;
import transaction.Account;
import reports.report;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account acc = new Account(1003, 6000);

        System.out.println("Account Number: "
                + acc.getaccountnumber());
        System.out.println("Initial Balance: "
                + acc.getbalance());

        System.out.print("Enter amount to deposit: ");
        double depositAmount = sc.nextDouble();
        acc.deposit(depositAmount);

        System.out.print("Enter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        acc.withdraw(withdrawAmount);

        report r = new report();
        r.generatereports(acc);

        sc.close();
    }
}
