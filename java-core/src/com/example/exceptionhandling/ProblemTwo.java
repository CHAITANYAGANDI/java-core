package com.example.exceptionhandling;

public class ProblemTwo {

    public static void main(String[] args) {

        try{

            int[] a = new int[3];
            System.out.println(a[4]);
        }

        catch(Exception e){
            System.out.println("Invalid array index");
        }

    }
}
