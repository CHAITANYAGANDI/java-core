package com.example.collections.stack;

import java.util.Stack;

public class StackForEachExample {

    public static void main(String[] args) {
        

        Stack<String> stack =  new Stack<>();

        stack.push("A");
        stack.push("B");
        stack.push("C");


    
        System.out.println(stack);

        for(String s:stack){

            System.out.println(s);

        }
        System.out.println(stack);


    }

}
