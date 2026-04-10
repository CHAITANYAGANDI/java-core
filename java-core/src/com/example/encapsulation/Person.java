package com.example.encapsulation;

public class Person {

    private String name;

    public void setName(String name){

        this.name= name;
    }

    public String getName(){

        return name;
    }

}


class PersonTest{

    public static void main(String[] args) {
        
        Person p = new Person();

        p.setName("Chaitanaya");
        System.out.println(p.getName());
    }
}