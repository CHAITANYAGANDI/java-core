package com.example.generics;


public class GenericTypeExample {

    public static void main(String[] args) {
        
        Box<String> nameBox = new Box<>();

        nameBox.setValue("Java");

        System.out.println(nameBox.getValue());
    }

}
