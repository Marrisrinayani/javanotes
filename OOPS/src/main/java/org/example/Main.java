package org.example;
import org.example.objcreation.Policy;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Policy p1=new Policy();
        p1.policyid=101;
        p1.policyname="Health Insurance";
        p1.premiumamount=5000;
        p1.display();
        p1.annualpremium();
        }
    }
