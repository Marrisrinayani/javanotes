package org.example.oopsandsolid;

public class Withdraw {

    public void withdraw(Account account, double amount) {
        if (amount <= account.balance) {
            account.balance -= amount;
            System.out.println("Withdraw successful: " + amount);
        } else {
            System.out.println("Not enough balance");
        }
    }
}
