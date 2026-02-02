package org.example.inheritance;

public class lungdisease extends healthpolicy{
    public String diseasename;
    public String severitylevel;

    public void displaylungdiseasedetails(){
        displayhealthpolicydetails();
        System.out.println("Disease Name: " + diseasename);
        System.out.println("Severity Level: " + severitylevel);
    }
}
