package com.example.exceptionhandling;

public class ProblemThree {

    public static void main(String[] args) {

        
            int a = 10;
            int b = 0;
        
        try{

            System.out.println(a/b);
        }

        catch(ArithmeticException e){

            System.out.println("Cannot divide by zero");
        }

        finally{

            System.out.println("program ended");
        }
    }

}
