package com.example.collections.hashsets;

import java.util.HashSet;


public class People {

    public static void main(String[] args) {
        
        HashSet<String> people = new HashSet<String>();

        people.add("Chaitanya");
        people.add("Sai");
        people.add("Ravi");

        // System.out.println(people.contains("Sai"));

        // people.remove("Ravi");
        
        // for(String p:people){

        //     System.out.println(p);
        // }

        // System.out.println(people.size());

        System.out.println(people.contains("Sai"));
        System.out.println(people.isEmpty());

        people.clear();

        System.out.println(people.isEmpty());

    }

}
