package org.example.oopsandsolid;

public class Deposit {

    public void deposit(Account account, double amount) {
        if (amount > 0) {
            account.balance += amount;
            System.out.println("Deposit successful: " + amount);
        }
    }
}
