package com.example.exceptionhandling;

public class ProblemFive {

    public static void main(String[] args) {
        
        String text = null;

        int[] arr = new int[3];


        try{

            System.out.println(text.length());
            System.out.println(arr[5]);
        }

        catch(NullPointerException e){

            System.out.println("Text is null");
        }

        catch(ArrayIndexOutOfBoundsException e){

            System.out.println("Invalid array index");
        }

        finally{

            System.out.println("Finished");
        }
    }

}
