package com.ajay.javafoundry.basics.datatypes;

public class VariableKindDemo {

    public static void main(String[] args) {
        VariableKind obj1 = new VariableKind();
        VariableKind obj2 = new VariableKind(3);
        System.out.println(VariableKind.staticVar);     // 10
        System.out.println(obj1.memberVar + obj2.memberVar);    // 9
        obj1.dummyMethod();     // 4
    }

}
