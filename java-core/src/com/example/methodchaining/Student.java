package com.example.methodchaining;

public class Student {

    String name;
    int age;

    Student setName(String name){

        this.name = name;
        return this;
    }

    Student setAge(int age){

        this.age = age;
        return this;
    }

    Student show(){

        System.out.println(this.name);
        System.out.println(this.age);

        return this;
    }

}


class StudentTest{

    public static void main(String[] args) {
        Student s = new Student();

        s.setName("Chaitanya").setAge(25).show();
    }

    
}