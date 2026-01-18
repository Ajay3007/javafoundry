package com.ajay.javafoundry.basics.datatypes;

public class InterfaceReferenceDemo {

    public static void main(String[] args) {
        Person sde1 = new Engineer();
        Person englishTeacher = new Teacher();
        Engineer sde2 = new Engineer();
        Teacher mathTeacher = new Teacher();

        // ERROR: Person is abstract; cannot be instantiated
        // Person person = new Person();
    }

}
