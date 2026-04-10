package com.example.cleanmethoddesign;

public class MethodDesignExample {

    public static int calculateTotal(int a, int b, int c){

        return a+b+c;

    }

    public static double calculateAverage(int total){

        return (double) total/3.0;
    }

    public static void main(String[] args) {
        
        int total = calculateTotal(80,90,70);
        double average = calculateAverage(total);
        
        System.out.println(total);
        System.out.println(average);
    }

}
