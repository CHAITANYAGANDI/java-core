package com.example.collections.queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueueForEachExample {

    public static void main(String[] args) {


        
        Queue<String> queue = new LinkedList<>();

        queue.offer("Red");
        queue.offer("Blue");
        queue.offer("Green");

        System.out.println(queue);

        for(String s:queue){

            System.out.println(s);
        }

        System.out.println(queue);
        
    }

}
