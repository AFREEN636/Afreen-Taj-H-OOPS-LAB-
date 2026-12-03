package reports;

import transaction.Account;

public class report {

    public void generatereports(Account account) {
        System.out.println("Transaction Report:");
        System.out.println("Account Number: "
                + account.getaccountnumber());
        System.out.println("Balance: "
                + account.getbalance());
    }
}
