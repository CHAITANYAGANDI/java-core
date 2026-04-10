package com.example.collections.stack;

import java.util.Stack;

public class StackSearchExample {

    public static void main(String[] args) {
        
        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Python");
        stack.push("C++");

        System.out.println(stack.search("C++"));
        System.out.println(stack.search("Python"));
        System.out.println(stack.search("Go"));
        

    }

}
