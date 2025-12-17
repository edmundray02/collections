package com.bpi.training.lecture.map.sorting;

import java.util.Map;
import java.util.TreeMap;

public class StudentTreeMapExample {
	
    public static void main(String[] args) {
    	
        // Create a TreeMap with Student as key and Integer as value (e.g., score)
        Map<Student, Integer> scoresMap = new TreeMap<>(new StudentAgeComparator());

        // Add some students and their scores
        scoresMap.put(new Student(1, "Bob", 25), 92);
        scoresMap.put(new Student(3, "Alice", 30), 85);
        scoresMap.put(new Student(2, "Charlie", 18), 78);

        // Print all entries
        System.out.println("Students sorted by Name:");
        for (Map.Entry<Student, Integer> entry : scoresMap.entrySet()) {
            System.out.println(entry.getKey() + " -> Score: " + entry.getValue());
        }

    } // End of main method

} // End of StudentTreeMapExample class
