package org.example.polymorphism;

public class main {
    public static void main(String[] args) {
         healthp p=new healthp();
         p.calculatePremium(25);
         System.out.println("Health Policy Premium: " + p.calculatePremium());
    }
}
