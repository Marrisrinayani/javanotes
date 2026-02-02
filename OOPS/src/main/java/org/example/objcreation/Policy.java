package org.example.objcreation;

public class Policy {
    public String policyname;
    public int policyid;
    public int premiumamount;

    public void display()
    {
        System.out.println(policyid);
    }
    public void annualpremium()
    {
        System.out.println(premiumamount*12);
    }

}
