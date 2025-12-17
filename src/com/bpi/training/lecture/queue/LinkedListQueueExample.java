package com.bpi.training.lecture.queue;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueueExample {

    public static void main(String[] args) {

        Queue<String> namesQueue = new LinkedList<>();

        namesQueue.add("Alice");
        namesQueue.add("Bob");
        namesQueue.add("Charlie");

        System.out.println("Queue: " + namesQueue);

        System.out.println("Removed: " + namesQueue.poll());
        System.out.println("Queue after poll: " + namesQueue);
                
        System.out.println("Iterating through the Queue:");
        for (String name : namesQueue) {
            System.out.println(name);
        }

    } // End of main method

} // End of LinkedListQueueExample class
