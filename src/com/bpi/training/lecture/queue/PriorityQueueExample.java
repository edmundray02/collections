package com.bpi.training.lecture.queue;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueExample {

    public static void main(String[] args) {

        Queue<String> namesQueue = new PriorityQueue<>();

        namesQueue.add("Charlie");
        namesQueue.add("Alice");
        namesQueue.add("Bob");

        System.out.println("PriorityQueue (natural order): " + namesQueue);

        System.out.println("Removed: " + namesQueue.poll());
        System.out.println("Queue after poll: " + namesQueue);

        System.out.println("Iterating through the PriorityQueue:");
        for (String name : namesQueue) {
            System.out.println(name);
        }
    } // End of main method

} // End of PriorityQueueExample
