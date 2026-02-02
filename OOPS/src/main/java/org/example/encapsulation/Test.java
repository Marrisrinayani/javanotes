package org.example.encapsulation;
public class Test {
    public static void main(String[] args) {
        customer c1 =new customer();
        c1.setCustomername("John Doe");
        c1.setCustomerid(101);
        c1.setCustomermail("sri@gmail.com");
        System.out.println("Customer Name: " + c1.getCustomername());
        System.out.println("Customer ID: " + c1.getCustomerid());
        System.out.println("Customer Mail: " + c1.getCustomermail());

    }
}
