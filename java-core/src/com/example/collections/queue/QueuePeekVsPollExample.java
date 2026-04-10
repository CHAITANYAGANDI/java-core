package com.example.collections.queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueuePeekVsPollExample {
    public static void main(String[] args) {
        
        Queue<String> queue = new LinkedList<>();

        queue.offer("One");
        queue.offer("Two");
        queue.offer("Three");

        System.out.println(queue.peek());

        System.out.println(queue);

        System.out.println(queue.poll());

        System.out.println(queue);
    }

}
