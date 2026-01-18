package com.ajay.javafoundry.basics.method.humanresource;

import com.ajay.javafoundry.basics.method.salesdept.Invoice;

public class EmployeeFirst {

    public void aboutEmployeeFirst(){
        System.out.println("This is Employee First Portal. It contains all employee related matters at one place.");
    }

    private void salaryDetails(){
        System.out.println("This is Salary Details. This is confidential.");
    }

    protected void personalDetails(){
        System.out.println("This is Personal Details. Don't share with strangers.");
    }

    void healthDetails(){
        System.out.println("This is Health Details. Don't share with strangers.");
    }

    public void getYourJobDetails(){
        JobPortal jobObj = new JobPortal();
        aboutEmployeeFirst();   // ALLOW: public method accessible in same class
        jobObj.aboutJobPortal();  // ALLOW: public method accessible in same package

        Invoice invoiceObj = new Invoice();
        invoiceObj.getInvoice();    // ALLOW: public method accessible through other package

        salaryDetails();    // ALLOW: private method accessible in same class

        /* 'referFriends()' has private access in 'com.ajay.javafoundry.basics.method.humanresource.JobPortal' */
        //jobObj.referFriends(); // DENY: private method CAN NOT be accessed from outside the class even in the same package

        /* 'getCTCDetails()' has private access in 'com.ajay.javafoundry.basics.method.salesdept.Invoice' */
        //invoiceObj.getCTCDetails(); // DENY: private method defined in other package CAN NOT be accessed

        personalDetails();  // ALLOW: protected method accessible in same class
        jobObj.referCloseFriends(); // ALLOW: protected method accessed through same package

        //invoiceObj.getBonusDetails(); // DENY: protected method CAN NOT be accessed through other package

        healthDetails();    // ALLOW: default method accessible in same class
        jobObj.bountyRefferal();    // ALLOW: default method accessible through the same package

        //invoiceObj.getRetentionDetails();   // DENY: default method CAN NOT be accessed through other package

    }

}
