package com.example.stringbuilder;

public class StringBuilderReplaceExample {


    public static void main(String[] args) {
        
        StringBuilder sb = new StringBuilder("Java");

        sb.replace(0,4,"Python");

        System.out.println(sb);
    }
}
