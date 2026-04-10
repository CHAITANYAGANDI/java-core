package com.example.exceptionhandling;

public class ProblemSix {

    public static void main(String[] args) {
        
        int age = -5;


        try{

            if (age<0){

                throw new ArithmeticException("Age cannot be negative");
            }
        }

        catch(Exception e){

            System.out.println(e.getMessage());
        }
    }

}
