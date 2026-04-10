package com.example.generics;

public class BoundedGenericExample {


    public static void main(String[] args) {
        
        NumberBox<Integer> box = new NumberBox<>();

        box.setValue(100);

        System.out.println(box.getValue());
    }

}
