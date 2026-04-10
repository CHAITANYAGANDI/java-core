package com.example.exceptionhandling;

public class ProblemFour {

    public static void main(String[] args) {
        
        String text = null;
        
        try{

            System.out.println(text.length());
        }
        
        catch(Exception e){

            System.out.println("String is null");
        }

        finally{

            System.out.println("Done");
        }
    }

}
