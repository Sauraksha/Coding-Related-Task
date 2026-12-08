package com.instanceblockdemo;

public class Student {



    // Instance initialization block
    {
        System.out.println("Instance block executed");
    }

    // Constructor
    Student() {
        System.out.println("Constructor executed");
    }

    void display() {
        System.out.println("Display method executed");
    }
}





