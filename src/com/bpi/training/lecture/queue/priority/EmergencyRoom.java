package com.bpi.training.lecture.queue.priority;

import java.util.PriorityQueue;
import java.util.Queue;

public class EmergencyRoom {

    private Queue<Patient> erQueue;

    public EmergencyRoom() {
        // Custom comparator: higher severity = higher priority
        erQueue = new PriorityQueue<>(
                (p1, p2) -> Integer.compare(p2.getSeverity(), p1.getSeverity())
        );
    }

    // Add a patient
    public void addPatient(Patient patient) {
        erQueue.add(patient);
        System.out.println("Added patient: " + patient);
    }

    // Treat next patient
    public void treatNextPatient() {
        Patient next = erQueue.poll();
        if (next != null) {
            System.out.println("Treating: " + next);
        } else {
            System.out.println("No patients in the ER.");
        }
    }

    // Show all patients
    public void showPatients() {
        System.out.println("Current ER queue: " + erQueue);
    }

    // Get current queue size
    public int queueSize() {
        return erQueue.size();
    }
    
} // End of EmergencyRoom class
