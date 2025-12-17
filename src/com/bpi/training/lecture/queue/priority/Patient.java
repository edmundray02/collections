package com.bpi.training.lecture.queue.priority;

public class Patient {
	
    private String name;
    private int severity; // Higher value = more severe

    public Patient(String name, int severity) {
        this.name = name;
        this.severity = severity;
    }

    public String getName() {
        return name;
    }

    public int getSeverity() {
        return severity;
    }

    @Override
    public String toString() {
        return name + " (Severity: " + severity + ")";
    }
    
} // End of Patient class
