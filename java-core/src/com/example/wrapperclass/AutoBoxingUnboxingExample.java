package com.example.wrapperclass;

public class AutoBoxingUnboxingExample {

    public static void main(String[] args) {
        //Autoboxing
        int a = 100;
        Integer b = a;

        System.out.println(b);

        //Unboxing
        Integer x = 200;
        int y = x;

        System.out.println(y);
    }

}
