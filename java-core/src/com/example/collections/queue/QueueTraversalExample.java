package com.example.collections.queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueueTraversalExample {

    public static void main(String[] args) {
        
        Queue<String> queue = new LinkedList<>();

        queue.offer("A");
        queue.offer("B");
        queue.offer("C");

        System.out.println(queue);

        while(!queue.isEmpty()){

            System.out.println(queue.poll());
        }

        System.out.println(queue);
    }

}
