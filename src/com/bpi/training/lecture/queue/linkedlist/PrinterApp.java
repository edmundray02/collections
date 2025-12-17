package com.bpi.training.lecture.queue.linkedlist;

public class PrinterApp {

    public static void main(String[] args) throws InterruptedException {
    	
        PrintQueue printerQueue = new PrintQueue();

        // Add print jobs
        printerQueue.addJob(new PrintJob("Document1.pdf", 5));
        printerQueue.addJob(new PrintJob("Report.docx", 10));
        printerQueue.addJob(new PrintJob("Image.png", 2));

        System.out.println("\nQueue size: " + printerQueue.queueSize());
        printerQueue.showJobs();

        // Process print jobs in FIFO order
        System.out.println("\nProcessing jobs:");
        while (printerQueue.queueSize() > 0) {
        	printerQueue.processNextJob();
            System.out.println("Queue size now: " + printerQueue.queueSize());
        }
        
    } // End of main method
    
} // End of PrinterApp class
