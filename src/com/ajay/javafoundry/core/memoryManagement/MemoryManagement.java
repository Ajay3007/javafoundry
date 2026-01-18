package com.ajay.javafoundry.core.memoryManagement;

public class MemoryManagement {

    public static void main(String[] args) {

        int primitiveVar = 10;
        Person personObj = new Person();
        String stringLiteral = "Memory";
        MemoryManagement memObj  = new MemoryManagement();
        memObj.memoryManagementTest(personObj);

    }

    private void memoryManagementTest(Person personObj){
        Person personObj2 = personObj;
        String stringLiteral2 = "Memory";
        String stringLiteral3 = new String("Memory");
    }

}
