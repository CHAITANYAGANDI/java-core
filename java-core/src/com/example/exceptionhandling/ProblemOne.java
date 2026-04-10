package com.example.exceptionhandling;

public class ProblemOne {

    public static void main(String[] args) {
        
        int a =10;
        int b = 0;

        try{

            System.out.println(a/b);
        }

        catch(Exception e){

            System.out.println("Cannot divide by zero");
            System.out.println(e);
        }

    }

}
