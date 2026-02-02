package org.example.oopsandsolid;

public class SavingsAccount extends Account {

    public SavingsAccount(int accountNumber, String holderName) {
        super(accountNumber, holderName);
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.04;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }
}
