package com.staticexample;

public class Employee {



    int id;
    String name;

    static String company = "TCS";

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name + " " + company);
    }
}




