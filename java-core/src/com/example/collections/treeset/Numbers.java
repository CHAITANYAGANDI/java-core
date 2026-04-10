package com.example.collections.treeset;

import java.util.TreeSet;


public class Numbers {

    public static void main(String[] args) {
        
        TreeSet<Integer> n = new TreeSet<>();
        TreeSet<String> names = new TreeSet<>();

        // n.add(50);
        // n.add(20);
        // n.add(40);
        // n.add(10);

        names.add("Chaitanya");
        names.add("Sai");
        names.add("Ravi");
        names.add("Alex");


        for(String values:names){

            System.out.println(values);
        }


    }

}
