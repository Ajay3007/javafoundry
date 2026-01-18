package com.ajay.javafoundry.basics.method.methodtype;

public class Doctor extends Person {

    public void profession() {
        System.out.println("Doctor profession");
    }

    @Override
    public void work() {
        System.out.println("Doctor work");
    }

}
