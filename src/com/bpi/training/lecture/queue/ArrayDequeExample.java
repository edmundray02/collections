package com.bpi.training.lecture.queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class ArrayDequeExample {

    public static void main(String[] args) {

        Queue<String> namesQueue = new ArrayDeque<>();

        namesQueue.add("Alice");
        namesQueue.add("Bob");
        namesQueue.add("Charlie");

        System.out.println("ArrayDeque as Queue: " + namesQueue);

        System.out.println("Removed: " + namesQueue.poll());
        System.out.println("Queue after poll: " + namesQueue);

        System.out.println("Iterating through the ArrayDeque:");
        for (String name : namesQueue) {
            System.out.println(name);
        }

        // Can also use it as a deque (double-ended queue)
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.addFirst("Zara");
        deque.addLast("Yanni");
        System.out.println("Deque: " + deque);

    } // End of main method

} // End of ArrayDequeExample class
