package com.bpi.training.lecture.queue.linkedlist;

import java.util.LinkedList;
import java.util.Queue;

public class PrintQueue {
	
    private Queue<PrintJob> jobQueue;

    public PrintQueue() {
        jobQueue = new LinkedList<>();
    }

    // Add a new print job
    public void addJob(PrintJob job) {
        jobQueue.add(job);
        System.out.println("Added job: " + job);
    }

    // Process (remove) the next print job
    public void processNextJob() throws InterruptedException {
        PrintJob job = jobQueue.poll();
        if (job != null) {
        	Thread.sleep(10000);
            System.out.println("Processing job: " + job);
        } else {
            System.out.println("No jobs in the queue.");
        }
    }

    // View all jobs in the queue
    public void showJobs() {
        System.out.println("Current Print Queue: " + jobQueue);
    }

    // Get queue size
    public int queueSize() {
        return jobQueue.size();
    }
    
} // End of PrintQueue class
