package com.ajay.javafoundry.basics.method.methodtype;

public class StaticMethod {

    int price = 20;
    static int burgerPrice = 80;

    public static int getOddSum(int a){
        int sum=0;
        for(int i=1;i<=a;i++){
            if(i%2==0){
                sum+=i;
            }
        }
        // printSum(sum);  // DENY: non-static method printSum(int) cannot be referenced from a static context
        /* Calling a non-static method! -> Tell which object you have to call upon */
        StaticMethod obj =new StaticMethod();
        obj.printSum(sum);
        return sum;
    }

    public static int incrementAndGetPrice() {
        // price++;     // DENY: non-static variable price cannot be referenced from a static context
        // return price;
        return -1;
    }

    public static int getBurgerPrice() {
        burgerPrice += 10;  // ALLOW: static method can access static instance variable but not non-static
        return burgerPrice;
    }

    public void printSum(int a) {   // non-static method can not be accessed through static method
        System.out.println("Sum is : " + a);
    }

}
