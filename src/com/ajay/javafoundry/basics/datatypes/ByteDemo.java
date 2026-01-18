package com.ajay.javafoundry.basics.datatypes;

public class ByteDemo {

    byte var;   // class member variable -> default value assigned 0

    public void dummyMethod() {
        byte localVar;
        System.out.println(var);    // 0
        // System.out.println(localVar);    // Throws compile time error -> local variable not initialized
    }

}
