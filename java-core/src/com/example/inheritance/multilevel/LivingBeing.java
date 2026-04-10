package com.example.inheritance.multilevel;


public class LivingBeing {

    String name;
    
}

class Animal extends LivingBeing{

    void eat(){

        System.out.println("Animal eats");
    }

}

class Dog extends Animal{

    void bark(){

        System.out.println("Dog barks");
    }
}

class DogTest{

    public static void main(String[] args) {
        
        Dog d = new Dog();

        d.name = "rocky";
        System.out.println(d.name);
        d.eat();
        d.bark();
    }
}