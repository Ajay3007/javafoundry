package com.ajay.javafoundry.basics.constructor;

public class EmployeeChainingThis {

    int empId;
    String empName;

    EmployeeChainingThis() {
        this(10);
    }

    EmployeeChainingThis(int empId) {
        this(empId, "Employee");
    }

    EmployeeChainingThis(String empName) {
        this(1, empName);
    }

    EmployeeChainingThis(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

}
