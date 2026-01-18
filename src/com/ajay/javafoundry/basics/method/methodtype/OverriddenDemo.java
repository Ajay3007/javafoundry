package com.ajay.javafoundry.basics.method.methodtype;

public class OverriddenDemo {

    public static void main(String[] args) {
        Person p = new Doctor();
        p.profession();     // Person's profession() is called
    }

}
