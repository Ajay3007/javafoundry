package com.ajay.javafoundry.basics.method.salesdept;

public class Invoice {

    public void getInvoice(){
        System.out.println("This is Invoice Portal");
    }

    private void getCTCDetails(){
        System.out.println("This is your CTC. Confidentiality Warning!!");
    }

    protected void getBonusDetails(){
        System.out.println("This is your Bonus. Should not be shared outside your department.");
    }

    void getRetentionDetails() {
        System.out.println("This is your retention details. Should not be shared outside your department.");
    }

}
