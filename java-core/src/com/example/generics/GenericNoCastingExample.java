package com.example.generics;

public class GenericNoCastingExample {

    public static void main(String[] args) {
        
        Box<String> box = new Box<>();

        box.setValue("Java");

        String value = box.getValue();

        System.out.println(value);
    }

}
