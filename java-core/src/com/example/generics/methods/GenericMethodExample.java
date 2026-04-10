package com.example.generics.methods;

class GenericMethodExample {

    public static <T> void printValue(T value){

        System.out.println(value);
    }

    
    public static void main(String[] args) {
        
        printValue("Hello");
        printValue(100);
        printValue(9.5);
    }

}


