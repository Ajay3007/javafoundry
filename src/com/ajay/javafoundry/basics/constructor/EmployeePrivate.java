package com.ajay.javafoundry.basics.constructor;

public class EmployeePrivate {
    int empId;
    String name;

    // private constructor
    private EmployeePrivate() {    // Nobody can call this constructor to create objects

    }

    // Since Employee() is private no class can create object of it
    // Then how will it call getInstance() to create an object?
    // So, getInstance() should be static
    public static EmployeePrivate getInstance() {
        return new EmployeePrivate();  // This will call its instructor and return object of it
    }

}
