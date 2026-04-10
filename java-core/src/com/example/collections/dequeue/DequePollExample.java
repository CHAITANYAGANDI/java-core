package com.example.collections.dequeue;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequePollExample {

    public static void main(String[] args) {
        
        Deque<String> deque = new ArrayDeque<>();


        deque.addLast("A");

        deque.addLast("B");

        System.out.println(deque.pollFirst());
        System.out.println(deque.pollLast());
        System.out.println(deque.pollFirst());
        System.out.println(deque.peekFirst());
        
    }


}
