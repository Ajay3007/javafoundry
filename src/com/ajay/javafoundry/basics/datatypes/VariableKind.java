package com.ajay.javafoundry.basics.datatypes;

public class VariableKind {

    int memberVar;  // member/instance variable
    static int staticVar = 10;   // static/class variable

    VariableKind() {
        memberVar = 6;
    }

    VariableKind(int a) { // a is Constructor variable
        memberVar = a;
    }

    public void dummyMethod() {

        byte localVar = 4;  // local variable
        System.out.println(localVar);

    }

}
