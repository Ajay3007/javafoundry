package com.ajay.javafoundry.basics.datatypes;

public class ClassReferenceDemo {

    public static void main(String[] args) {
        Employee empObj = new Employee();
        empObj.empId = 110010;
        modify(empObj);
        System.out.println(empObj.empId);   // 110025
    }

    private static void modify(Employee employee) {
        employee.empId = 110025;
    }

}
