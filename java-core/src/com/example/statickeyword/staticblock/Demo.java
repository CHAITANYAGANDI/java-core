package com.example.statickeyword.staticblock;

public class Demo {

    static{

        System.out.println("Static block execute");
    }

    Demo(){

        System.out.println("Constructor executed");
    }

}


class DemoTest{

    public static void main(String[] args) {
        
        Demo d1 = new Demo();

        Demo d2 = new Demo();

    }
}