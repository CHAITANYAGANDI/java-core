package com.example.collections.queue;

import java.util.Queue;
import java.util.LinkedList;
public class ProblemOne {

    public static void main(String[] args) {
        
        Queue<String> queue = new LinkedList<>();
        Queue<Integer> queueNumbers = new LinkedList<>();

        queue.add("Alex");

        queue.add("Beth");

        queue.add("Chaitanya");

        queueNumbers.offer(10);
        queueNumbers.offer(20);
        queueNumbers.offer(30);

        System.out.println(queueNumbers);

        System.out.println(queueNumbers.poll());

        System.out.println(queueNumbers);

        System.out.println(queueNumbers.peek());

        // System.out.println(queue.peek());

        // System.out.println(queue);

        // queue.remove();

        // System.out.println(queue);

        // System.out.println(queue.isEmpty());

    }

}
