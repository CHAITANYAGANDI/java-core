package com.example.generics;

public class RawTypeCastingExample {

    public static void main(String[] args) {
        
        Box rawBox = new Box();

        rawBox.setValue("Java");

        String value  = (String) rawBox.getValue();

        System.out.println(value);
    }

}
