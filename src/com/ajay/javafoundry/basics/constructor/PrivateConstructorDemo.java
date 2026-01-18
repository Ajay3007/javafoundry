package com.ajay.javafoundry.basics.constructor;

public class PrivateConstructorDemo {

    public static void main(String[] args) {

        // DENY: java: Employee() has private access in Employee
        // Employee emp = new Employee();

        EmployeePrivate emp = EmployeePrivate.getInstance();  // return new Employee Object

    }

}
