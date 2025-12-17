package com.bpi.training.lecture.set;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {

    public static void main(String[] args) {

        Set<String> students = new LinkedHashSet<>();

        students.add("Faye");
        students.add("Bob");
        students.add("Alice");
        students.add("Charlie");
        students.add("Bob");
        students.add(null);
        
        
//        boolean exist = students.contains("Faye");
//        System.out.print(exist);

//        System.out.println("Size: " + students.size());
//        System.out.println("Students in the Set: " + students);

//        System.out.println("Removing Alice from the Set: " + students.remove("Alice"));
//        System.out.println("After removing Alice: " + students);
//
        System.out.println("Iterating through the Set:");
        for (String student : students) {
            System.out.println(student);
        }

    } // End of main method

} // End of LinkedHashSetExample
