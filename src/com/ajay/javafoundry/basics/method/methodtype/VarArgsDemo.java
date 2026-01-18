package com.ajay.javafoundry.basics.method.methodtype;

public class VarArgsDemo {

    public static void main(String[] args) {

        Calculation calcObj = new Calculation();
        int total = calcObj.sum(1, 3);
        System.out.println(total);
        total = calcObj.sum(1, 3, 5, 9, 10, 4, 4, 4, 4);
        System.out.println(total);

        total = calcObj.squareSum(2, true, 3, 4, 1, 2, 3);
        System.out.println(total);

    }

}
