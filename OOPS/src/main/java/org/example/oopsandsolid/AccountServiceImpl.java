package org.example.oopsandsolid;

public class AccountServiceImpl implements AccountService {

    private Account account;

    public AccountServiceImpl(Account account) {
        this.account = account;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            account.balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= account.balance) {
            account.balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    @Override
    public void showBalance() {
        System.out.println("Current Balance: " + account.getBalance());
    }
}
