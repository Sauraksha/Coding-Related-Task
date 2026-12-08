package com.counterobject;

public class Student {



    static int count = 0;

    Student() {
        count++;
    }

    static void displayCount() {
        System.out.println("Total objects created: " + count);
    }
}


}
