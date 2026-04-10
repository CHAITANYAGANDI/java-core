package com.example.superkeyword;

public class Person{

    String name;

    Person(String name){

        this.name = name;

    }
}

class Student extends Person{

    int marks;

    Student(String name, int marks){

        super(name);
        this.marks = marks;
    }


    void display(){

        System.out.println("Name: "+name);
        System.out.println("Marks: "+marks);
    }
}

class StudentTest{

    public static void main(String[] args) {
        
        Student s = new Student("Chaitanya", 95);
        s.display();
    }
}
