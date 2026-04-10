package com.example.generics;



public class RawTypeVsGenericExample {

    public static void main(String[] args) {


        Box<String> box = new Box<>();

        box.setValue("Hello");
        System.out.println(box.getValue());

    
        Box rawBox = new Box();
        rawBox.setValue("Java");
        System.out.println(rawBox.getValue());
        
        
    }
    
}
