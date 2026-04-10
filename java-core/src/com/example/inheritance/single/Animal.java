package com.example.inheritance.single;

public class Animal {
    
    String name;

    void sound(){
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal{

    void bark(){
        System.out.println("Dog barks");
    }
}

class AnimalTest{

    public static void main(String[] args) {
        
        Dog d = new Dog();

        d.name = "Rocky";
        System.out.println(d.name);
        d.sound();
        d.bark();
    }
}

