package com.example.accessmodifiers;

public class Person {

    public String name = "Chaitanya";

    private int age = 25;

    public void showName(){

        System.out.println(name);
    }

    public void showAge(){

        System.out.println(age);
    }

}


class PersonTest{

    public static void main(String[] args) {
        
        Person p = new Person();

        p.showName();
        p.showAge();
    }



}