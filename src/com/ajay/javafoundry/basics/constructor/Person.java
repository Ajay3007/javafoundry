package com.ajay.javafoundry.basics.constructor;

public class Person {

    int age;

    Person() {
        System.out.println("Person constructor : no args");
    }

    // this constructor should be called by its child if inherited
    Person(int age) {
        this.age = age;
    }

}
