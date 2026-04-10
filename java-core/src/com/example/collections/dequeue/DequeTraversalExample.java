package com.example.collections.dequeue;

import java.util.Deque;
import java.util.ArrayDeque;

public class DequeTraversalExample {

    public static void main(String[] args) {
        
        Deque<Integer> deque = new ArrayDeque<>();

        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);

        System.out.println(deque);

        while(!deque.isEmpty()){

            System.out.println(deque.pollFirst());
        }

        System.out.println(deque);
    }

}
