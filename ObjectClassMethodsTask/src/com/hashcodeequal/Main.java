package com.hashcodeequal;

public class Main {
	
	    public static void main(String[] args) {

	        Student s1 = new Student(101, "Rahul");
	        Student s2 = new Student(101, "Rahul");

	        System.out.println(s1.equals(s2));
	        System.out.println(s1.hashCode());
	        System.out.println(s2.hashCode());
	    }
	}

