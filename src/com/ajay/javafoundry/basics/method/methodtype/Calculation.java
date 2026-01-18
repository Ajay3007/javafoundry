package com.ajay.javafoundry.basics.method.methodtype;

public class Calculation {

    public int sum(int ... numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    //  Only one variable argument can be present in the method
//    public int sum2(int ... numbers, int ... numbers2) {    // DENY
//    }

    // Vararg parameter must be the last in the list
//    public int sum3(int ... numbers, int x) {   // DENY
//    }

    public int squareSum(int x, boolean flag, int ... numbers) { // ALLOW
        int total = 0;
        for (int number : numbers) {
            total += (int)Math.pow(number, x);
        }
        return total;
    }

}
