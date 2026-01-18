package com.ajay.javafoundry.basics.datatypes;

public class TypeConversion {

    public static void main(String[] args) {
        /* 1. Widening/Automatic conversion */
        byte b = 127;
        int varX = b;
        System.out.println(varX);   // 127

        float f = 127.5f;
        double d = f;
        System.out.println(d);      // 127.5


        /* 2. Downcasting/Explicit conversion */
        long varLong = 1270;
        // int varInt = varLong;   // ERROR:: java: incompatible types: possible lossy conversion from long to int
        int varInt = (int)varLong;
        System.out.println(varInt); // 1270

        // Drawback in Downcasting
        // byte range = [-128, 127]
        int x = 130;
        byte y  = (byte)x;
        System.out.println(y);  // -126

        /* 3. Promotion During Expression */
        byte m = 127;
        byte n = 1;
        // byte k = m + n;     // ERROR:: java: incompatible types: possible lossy conversion from long to int
        // Two solution:
        int k1 = m + n;
        byte k2 = (byte) (m + n);
        System.out.println(k1);     // 128
        System.out.println(k2);     // -128

        /* 4. Explicit casting during expression */
        int i = 10;
        double j = 10.0;
        //int sum = i + j;    // ERROR:: java: incompatible types: possible lossy conversion from long to int
        // can be resolve by either promoting sum to double or typecasting it to int
        double sum1 = i + j;
        System.out.println(sum1);   // 20.0
        int sum2 = (int) (i + j);
        System.out.println(sum2);   // 20

    }

}
