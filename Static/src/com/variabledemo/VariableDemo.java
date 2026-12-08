package com.variabledemo;

public class VariableDemo {


	    public static void main(String[] args) {

	        Employee e1 = new Employee(101, "Amit");
	        Employee e2 = new Employee(102, "Rahul");

	        e1.display();
	        e2.display();

	        // Change static variable
	        Employee.company = "Infosys";

	        System.out.println("After changing company:");

	        e1.display();
	        e2.display();
	    }
	}


