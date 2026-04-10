package com.example.generics;

public class BoundedGenericDoubleExample {


    public static void main(String[] args) {
        
        NumberBox<Double> box = new NumberBox<>();

        box.setValue(99.50);

        System.out.println(box.getValue());
    }


}
