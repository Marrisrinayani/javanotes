package org.example.polymorphism;

public class healthp extends policy{
    @Override
    double calculatePremium() {
        return 800.0;
    }
    public void calculatePremium(int age) {
        if(age<30){
            System.out.println(600.0);
        }else{
            System.out.println(900.0);
        }
    }
}

