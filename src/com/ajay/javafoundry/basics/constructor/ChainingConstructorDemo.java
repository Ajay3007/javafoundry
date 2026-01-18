package com.ajay.javafoundry.basics.constructor;

public class ChainingConstructorDemo {

    public static void main(String[] args) {
        EmployeeChainingThis emp  = new EmployeeChainingThis("Joy");
        EmployeeChainingThis emp2  = new EmployeeChainingThis();
        System.out.println(emp.empId + " " + emp.empName);  // 1 Joy
        System.out.println(emp2.empId + " " + emp2.empName);    // 10 Employee
    }

}
