package com.bpi.training.lecture.list;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {

    public static void main(String[] args) {

        List<String> students = new LinkedList<>();
        
        List<String> studentsList = new LinkedList<>(Arrays.asList("Alice", "Bob", "Charlie"));
        
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("Bob"); // duplicate allowed

        System.out.println("Students in the LinkedList: " + students);

        // Add elements at the beginning and end
        students.addFirst("Zara");
        students.addLast("David");
        System.out.println("After adding first and last: " + students);

        // Remove elements
        students.remove("Alice"); // remove by value
        students.removeFirst();   // remove first element
        students.removeLast();    // remove last element
        System.out.println("After removals: " + students);

        System.out.println("First student: " + students.getFirst());
        System.out.println("Last student: " + students.getLast());

        System.out.println("Iterating through the LinkedList:");
        for (String student : students) {
            System.out.println(student);
        }

    } // End of main method

} // End of LinkedListExample class
