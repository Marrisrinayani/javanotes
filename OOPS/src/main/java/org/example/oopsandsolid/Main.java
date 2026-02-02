package org.example.oopsandsolid;

public class Main {

    public static void main(String[] args) {

        SavingsAccount account =
                new SavingsAccount(101, "Rahul");

        AccountService service =
                new AccountServiceImpl(account);

        service.deposit(1000);
        service.withdraw(300);
        service.showBalance();

        account.calculateInterest();
        service.showBalance();
    }
}
