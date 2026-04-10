package com.example.collections.arraylist;

import java.util.ArrayList;

public class Students {

    public static void main(String[] args) {
        
        ArrayList<String> names = new ArrayList<>();

        names.add("Chaitanya");
        names.add("Sai");
        names.add("Gandi");

        // System.out.println(names.get(0));

        // names.set(1,"Ravi");

        // names.remove(2);

        // for(String s:names){
        //     System.out.println(s);
        // }

        // System.out.println("Size of the list: "+names.size());

        System.out.println( names.contains("Chaitanya"));
        System.out.println(names.contains("Alex"));
        
        System.out.println(names.isEmpty());

        names.remove(0);
        names.remove(0);

        names.remove(0);

        System.out.println(names.isEmpty());
    }

}
