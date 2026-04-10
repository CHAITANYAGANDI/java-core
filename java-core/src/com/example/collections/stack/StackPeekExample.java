package com.example.collections.stack;

import java.util.Stack;

public class StackPeekExample {


    public static void main(String[] args) {
        

        Stack<String> stack =  new Stack<>();

        stack.push("Java");
        stack.push("Python");
        stack.push("C++");


        System.out.println(stack.peek());
        System.out.println(stack);
        System.out.println(stack.pop());
        System.out.println(stack.peek());


    }

}
