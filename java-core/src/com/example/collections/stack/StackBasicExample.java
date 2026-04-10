package com.example.collections.stack;

import java.util.Stack;

public class StackBasicExample {

    public static void main(String[] args) {
        

        Stack<String> stack =  new Stack<>();

        stack.push("Book");
        stack.push("Pen");
        stack.push("Laptop");

        System.out.println(stack);

        System.out.println(stack.peek());

        System.out.println(stack.pop());

        System.out.println(stack);
    }

}
