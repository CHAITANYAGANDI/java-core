package com.example.collections.queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueuePollExample {

    public static void main(String[] args) {
        
        
        Queue<Integer> queueNumbers = new LinkedList<>();


        queueNumbers.offer(100);
        queueNumbers.offer(200);


        System.out.println(queueNumbers.poll());

        System.out.println(queueNumbers.poll());

        System.out.println(queueNumbers.poll());

        System.out.println(queueNumbers.peek());
    }

}
