package com.ajay.javafoundry.basics.constructor;

public class ChainingConstructorSuperDemo {

    public static void main(String[] args) {

        // First Parent constructor(Person) will be called then child constructor(Scientist)
        Scientist scientist = new Scientist();
        /* Output:
        * Person constructor : no args
        * Scientist constructor : no args
        * */

        Scientist scientist2 = new Scientist(55041001, 40);
        System.out.println("Employee ID : " + scientist2.empId + ", Age : " + scientist2.age);
        /* Output:
         * Employee ID : 55041001, Age : 40
         * */

    }

}
