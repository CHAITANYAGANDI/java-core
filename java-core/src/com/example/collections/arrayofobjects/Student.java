package com.example.collections.arrayofobjects;

public class Student {

    String name;
    int age;

    Student(String name, int age){

        this.name = name;
        this.age = age;
    }

    void showStudent(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
}

class StudentTest{

    public static void main(String[] args) {

        Student[] students = new Student[3];

        students[0] = new Student("Alex",21);
        students[1] = new Student("Beth",22);
        students[2] = new Student("Chaitanya",23);

       for(Student s:students){

            s.showStudent();
       }
    }
}
