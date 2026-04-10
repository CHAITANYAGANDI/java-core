package com.example.collections.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueueEmptyExample {
    public static void main(String[] args) {
            
            PriorityQueue<Integer>  pq = new PriorityQueue<>();

            pq.add(5);
            pq.add(1);

            System.out.println(pq.poll());
            System.out.println(pq.poll());
            System.out.println(pq.poll());
            System.out.println(pq.peek());

        }
}
