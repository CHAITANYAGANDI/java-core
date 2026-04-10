package com.example.collections.stack;

import java.util.Stack;

public class StackEmptyExample {

    public static void main(String[] args) {
        
        Stack<Integer> stack =  new Stack<>();

        stack.push(10);
        stack.push(20);

        System.out.println(stack.pop());

        System.out.println(stack.pop());

        System.out.println(stack.isEmpty());
    }

}
