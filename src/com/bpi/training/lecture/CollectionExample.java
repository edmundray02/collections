package com.bpi.training.lecture;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CollectionExample {

    public static void main(String[] args) {

        // ------------------------------
        // Without a Collection
        // ------------------------------
        String student1 = "Alice";
        String student2 = "Bob";
        String student3 = "Charlie";
        String student4 = "Ed";
        String student5 = "James";

//        System.out.println("Without a Collection:");
//        System.out.println(student1);
//        System.out.println(student2);
//        System.out.println(student3);
//        
//        
        // ------------------------------
        // With a Collection (ArrayList)
        // ------------------------------
        List<String> students = new ArrayList<>();
                   
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("Dennis");
        students.add("Eric");
        students.add("Fred");
        students.add("Enzo");
                
        System.out.println(students.get(students.size()-1));

        
//        String[] students = new String[5];
//        students[0] = "Alice";
//        students[1] = "Bob";
//        students[2] = "Charlie";
//        students[3] = "Ed";
//        students[4] = "James";

    }
}
