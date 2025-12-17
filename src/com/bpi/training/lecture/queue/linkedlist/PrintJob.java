package com.bpi.training.lecture.queue.linkedlist;

public class PrintJob {
	
    private String documentName;
    private int pages;

    public PrintJob(String documentName, int pages) {
        this.documentName = documentName;
        this.pages = pages;
    }

    public String getDocumentName() {
        return documentName;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return documentName + " (" + pages + " pages)";
    }
    
} // End of PrintJob class

