package com.example.cleanmethoddesign;

public class MethodDisplayExample {

    public static int calculateTotal(int a, int b, int c){

        return a+b+c;

    }

    public static double calculateAverage(int total){

        return (double) total/3.0;
    }

    public static void displayResult(int total, double average){

        System.out.println("Total: "+total);

        System.out.println("Average: "+average);
    }

        public static void main(String[] args) {
        
        int total = calculateTotal(80,90,70);
        double average = calculateAverage(total);
        
        displayResult(total, average);
    }



}
