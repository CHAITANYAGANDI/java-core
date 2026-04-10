package com.example.collections.dequeue;

import java.util.Deque;
import java.util.ArrayDeque;

public class DequeBasicExample {

    public static void main(String[] args) {
        
        Deque<String> deque = new ArrayDeque<>();

        deque.addFirst("Front");

        deque.addLast("Middle");

        deque.addFirst("Start");

        System.out.println(deque);

        System.out.println(deque.peekFirst());

        System.out.println(deque.peekLast());
    }

}
