package com.ajay.javafoundry.basics.method.humanresource;

import com.ajay.javafoundry.basics.method.salesdept.Invoice;

public class JobPortal extends Invoice {

    public void aboutJobPortal(){
        System.out.println("This is Job Portal Portal. Find your job details here.");
        getBonusDetails();  // ALLOW: protected method accessible in sub class(child class)
        //getRetentionDetails();  //DENY: default method NOT accessible in sub class(child class)

    }

    private void referFriends() {
        System.out.println("Please refer your friends.");
    }

    protected void referCloseFriends() {
        System.out.println("Please refer your closed friends only.");
    }

    void bountyRefferal() {
        System.out.println("This is your Bounty money subject to refferal. Dont share outside your organisation.");
    }

}
