package com.ajay.javafoundry.basics.constructor;

public class Scientist extends Person {

    int empId;

    Scientist() {
        // super(); -> this is hidden, java calls it by default
        System.out.println("Scientist constructor : no args");
    }

    Scientist(int empId, int age) {
        super(age);
        this.empId = empId;
    }

}
