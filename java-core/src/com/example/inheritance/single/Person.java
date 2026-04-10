package com.example.inheritance.single;

public class Person{

    String name;
    int age;
}

class Student extends Person{

    int marks;

}

class StudentTest{
    public static void main(String[] args){

        Student s1 = new Student();

        s1.name = "Chaitanya";
        s1.age = 25;
        s1.marks = 89;

        System.out.println("Name: "+s1.name);
        System.out.println("Age: "+s1.age);
        System.out.println("Marks: "+s1.marks);
    }
}
