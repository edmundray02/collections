package com.bpi.training.lecture.queue.priority;

public class EmergencyRoomApp {

    public static void main(String[] args) {

        EmergencyRoom er = new EmergencyRoom();

        // Add patients
        er.addPatient(new Patient("Alice", 4));
        er.addPatient(new Patient("Bob", 7));
        er.addPatient(new Patient("Charlie", 5));
        er.addPatient(new Patient("Diana", 10));

        System.out.println("\nQueue size: " + er.queueSize());
        er.showPatients();

        // Treat patients based on priority
        System.out.println("\nTreating patients:");
        while (er.queueSize() > 0) {
            er.treatNextPatient();
            System.out.println("Queue size now: " + er.queueSize());
        }
    } // End of main method
    
} // End of EmergencyRoomApp
