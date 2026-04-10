package com.example.statickeyword;

public class Student {

    static String college = "Northeastern University";

    String name;

}


class StudentTest{

    public static void main(String[] args) {
        
        Student s1 = new Student();
        Student s2 = new Student();
 
        s1.name = "chaitanya";
        s2.name = "sai";

        System.out.println(s1.name);
        System.out.println(s2.name);

        System.out.println(Student.college);
    }
}