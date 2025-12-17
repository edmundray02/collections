package com.bpi.training.lecture.queue.arrayqueuedeque;

import java.util.ArrayDeque;
import java.util.Queue;

public class CustomerServiceQueue {

    private Queue<Customer> queue;

    public CustomerServiceQueue() {
        queue = new ArrayDeque<>();
    }

    // Add customer to the queue
    public void addCustomer(Customer customer) {
        queue.offer(customer);
        System.out.println("Added customer: " + customer);
    }

    // Serve the next customer
    public void serveNextCustomer() {
        Customer customer = queue.poll();
        if (customer != null) {
            System.out.println("Serving customer: " + customer);
        } else {
            System.out.println("No customers in the queue.");
        }
    }

    // Show all waiting customers
    public void showQueue() {
        System.out.println("Current queue: " + queue);
    }

    // Get queue size
    public int queueSize() {
        return queue.size();
    }
    
} // End of CustomerServiceQueue
