package org.example.inheritance;

public class main {
    public static void main(String[] args) {
        healthpolicy hp = new healthpolicy();
        lungdisease l =new lungdisease();
        l.policyname = "Health Plus";
        l.policyamount = 5000;
        l.termduration = "10 years";
        l.severitylevel="High";
        l.diseasename="Asthma";
        l.displaylungdiseasedetails();

    }
}
