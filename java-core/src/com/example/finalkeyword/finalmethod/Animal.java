package com.example.finalkeyword.finalmethod;

public class Animal {

    final void eat(){

        System.out.println("Animal eats");
    }

}


class Dog extends Animal{

    void bark(){

        System.out.println("'Dog barks'");
    }
}

class DogTest{

    public static void main(String[] args) {
        
        Dog d = new Dog();

        d.eat();
        d.bark();
    }
}