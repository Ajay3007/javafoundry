package com.ajay.javafoundry.basics.method.methodtype;

public class StaticMethodDemo {

    public static void main(String[] args) {
        StaticMethod obj = new StaticMethod();
        int sum = obj.getOddSum(11);    // Don't need to call by obj
        System.out.println(sum);

        int sum2 = StaticMethod.getOddSum(25);  // Static method can be called directly by their class name
        System.out.println(sum2);

        int currentBurgerPrice = StaticMethod.getBurgerPrice();
        System.out.println(currentBurgerPrice);
    }

}
