package com.example.collections.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueueStringExample {

        public static void main(String[] args) {
            
            PriorityQueue<String>  pq = new PriorityQueue<>();

            pq.add("Banana");
            pq.add("Apple");
            pq.add("Mango");

            System.out.println(pq.peek());

            System.out.println(pq.poll());
            System.out.println(pq.poll());
            System.out.println(pq.poll());

        
        }
}
