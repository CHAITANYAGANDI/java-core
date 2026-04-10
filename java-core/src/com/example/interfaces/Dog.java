package com.example.interfaces;

public class Dog implements Animal{

    @Override
    public void sound(){
        System.out.println("Dog barks");
    }

}


class DogTest{

    public static void main(String[] args) {
        Dog d = new Dog();

        d.sound();
    }
}