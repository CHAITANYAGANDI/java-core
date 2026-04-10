package com.example.collections.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueuePeekExample {

    public static void main(String[] args) {
        
        PriorityQueue<Integer>  pq = new PriorityQueue<>();

        pq.add(40);
        pq.add(15);
        pq.add(25);

        System.out.println(pq.peek());


        System.out.println(pq);

        System.out.println(pq.poll());
        System.out.println(pq.peek());

}
}