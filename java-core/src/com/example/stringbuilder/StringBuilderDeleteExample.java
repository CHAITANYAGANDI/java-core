package com.example.stringbuilder;

public class StringBuilderDeleteExample {
    public static void main(String[] args) {
        
        StringBuilder sb = new StringBuilder("Java Programming");

        sb.delete(4,5);

        System.out.println(sb);
    }
}
