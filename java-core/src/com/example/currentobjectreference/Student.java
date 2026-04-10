package com.example.currentobjectreference;

public class Student {


    String name;

    Student setName(String name){

        this.name = name;
        return this;
    }


    void showName(){

        System.out.println(this.name);
    }

}


class StudentTest{

    public static void main(String[] args) {
        
        Student s = new Student();

        s.setName("Chaitanya");
        s.showName();
    }
}