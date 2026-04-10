package com.example.constructor.constructorchaining;

public class Student {

    String name;
    int age;

    Student(){this("unknown",0);}

    Student(String name){
        this(name,0);
    }

    Student(String name, int age){

        this.name = name;
        this.age = age;
    }

    void showStudent(){

        System.out.println("Student Name: "+name);
        System.out.println("Student age: "+age);
    }

}

class StudentTest{

    public static void main(String[] args) {
        
        Student s1 = new Student();
        Student s2 = new Student("Chaitanya");
        Student s3 = new Student("Chaitanya",25);

        s1.showStudent();
        s2.showStudent();
        s3.showStudent();
    }
}
