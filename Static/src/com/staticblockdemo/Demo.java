package com.staticblockdemo;

public class Demo {



    static {
        System.out.println("Static block executed");
    }

    Demo() {
        System.out.println("Constructor executed");
    }

    void display() {
        System.out.println("Display method executed");
    }
}




