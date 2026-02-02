package org.example.encapsulation;

public class customer {
    private String customername;
    private int customerid;
    private String customermail;

    public customer(String customername, int customerid, String customermail) {
        this.customername = customername;
        this.customerid = customerid;
        this.customermail = customermail;
    }
    public customer() {
    }

    public void setCustomername(String customername) {
        this.customername = customername;
    }

    public void setCustomerid(int customerid) {
        this.customerid = customerid;
    }

    public void setCustomermail(String customermail) {
        this.customermail = customermail;
    }

    public String getCustomername() {
        return customername;
    }

    public int getCustomerid() {
        return customerid;
    }

    public String getCustomermail() {
        return customermail;
    }
}
