package com.ajay.javafoundry.basics.method.methodtype;

public class StaticMethodDefine {

    static int carPrice = 40;

    // valid static method definition since it doesn't use any instance variable
    public static int sum(int a, int b) {
        int total = a + b;
        return total;
    }

    public int sum2(int a, int b) { // valid non-static method
        int total = a + b;
        carPrice += total;
        return total;
    }

    public static int sum3(int a, int b) { // Beware: static method using an instance variable
        int total = a + b;
        // Any object can change and modify carPrice which can lead to unexpected result
        carPrice += total;
        return total;
    }

}
