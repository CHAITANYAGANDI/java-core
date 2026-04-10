package com.example.accessmodifiers.protectedaccess;

public class Person {
    
    protected String name = "Chaitanya";

}


class Student extends Person{

    void showName(){

        System.out.println(name);
    }
}

class StudentTest{

    public static void main(String[] args) {
        
        Student s = new Student();
        s.showName();
    }


}