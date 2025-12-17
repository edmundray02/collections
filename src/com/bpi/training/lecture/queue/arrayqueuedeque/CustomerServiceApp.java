package com.bpi.training.lecture.queue.arrayqueuedeque;

public class CustomerServiceApp {

    public static void main(String[] args) {
    	
        CustomerServiceQueue serviceQueue = new CustomerServiceQueue();

        // Add customers
        serviceQueue.addCustomer(new Customer("Alice", 101));
        serviceQueue.addCustomer(new Customer("Bob", 102));
        serviceQueue.addCustomer(new Customer("Charlie", 103));

        System.out.println("\nQueue size: " + serviceQueue.queueSize());
        serviceQueue.showQueue();

        // Serve customers in FIFO order
        System.out.println("\nServing customers:");
        while (serviceQueue.queueSize() > -1) {
            serviceQueue.serveNextCustomer();
            System.out.println("Queue size now: " + serviceQueue.queueSize());
        }
        
    } // End of main method
    
} // End of CustomerServiceApp class
