package com.example.collections.dequeue;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeForEachExample {

    public static void main(String[] args) {
        
        Deque<String> deque = new ArrayDeque<>();
        deque.addLast("Red");
        deque.addLast("Blue");
        deque.addLast("Green");

        System.out.println(deque);

        for(String items:deque){

            System.out.println(items);
        }

        System.out.println(deque);
    }

}
