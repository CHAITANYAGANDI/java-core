package com.example.collections.linkedhashset;

import java.util.LinkedHashSet;

public class People {

    public static void main(String[] args) {
        
        LinkedHashSet<String> p = new LinkedHashSet<>();

        p.add("chaitanya");
        p.add("sai");
        p.add("ravi");

        for(String i:p){

            System.out.println(i);
        }

    }

}
