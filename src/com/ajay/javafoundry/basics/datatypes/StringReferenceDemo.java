package com.ajay.javafoundry.basics.datatypes;

public class StringReferenceDemo {

    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "hello";
        System.out.println(s1 == s2);   // true
        System.out.println(s1.equals(s2));  // true

        String s3 = new String("hello");
        System.out.println(s1.equals(s3));  // true
        System.out.println(s1 == s3);   // false
    }

}
