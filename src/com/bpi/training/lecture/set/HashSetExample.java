package com.bpi.training.lecture.set;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {

    public static void main(String[] args) {

        Set<String> students = new HashSet<>();

        students.add("Charlie");
        students.add("Alice");
        students.add("Bob");

        System.out.println("Size: " + students.size());
        System.out.println("Students in the Set: " + students);

        System.out.println("Iterating through the Set:");
        for (String student : students) {
            System.out.println(student);
        }
    } // End of main method

} // End of HashSetExample class
