package org.example.inheritance;

public class healthpolicy  extends policies{
    public String termduration;
    public void displayhealthpolicydetails(){
        displaypolicydetails();
        System.out.println("Term Duration: " + termduration);
    }
}

