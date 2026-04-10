package com.example.collections.hashmaps;

import java.util.HashMap;
import java.util.Map;

public class Students {

    public static void main(String[] args) {
        
        HashMap<String, Integer> std = new HashMap<String, Integer>();

        std.put("Chaitanya",95);
        std.put("Sai",88);
        std.put("Ravi",76);

        // for(Map.Entry<String, Integer> entry : std.entrySet()){

        //     System.out.println("Name: "+entry.getKey()+" Marks: "+std.get(entry));
        // }

        // System.out.println(std.get("Sai"));

        // System.out.println(std.containsKey("Ravi"));

        // System.out.println(std.size());

        // std.replace("Sai",90);

        // std.remove("Ravi");

        // for(Map.Entry<String, Integer> entry: std.entrySet()){

        //     System.out.println("Name: "+entry.getKey()+" Marks: "+entry.getValue());
        // }

        System.out.println(std.containsValue(90));

        std.clear();

        System.out.println(std.isEmpty());


    }

}
