package com.hashcodeequal;

public class Student {


    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Student s = (Student) obj;

        return id == s.id && name.equals(s.name);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, name);
    }
}




