package com.example.collections.treeset;
import java.util.TreeSet;
public class NumberElements {

    public static void main(String[] args) {
        
        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(20);
        numbers.add(40);
        numbers.add(10);
        numbers.add(20);

        for(int i:numbers){

            System.out.println(i);
        }

       System.out.println(numbers.first()); 
    
       System.out.println(numbers.last());

    }

}
