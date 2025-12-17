package com.bpi.training.lecture.map;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {

    public static void main(String[] args) {

        Map<String, Integer> nameToAgeMap = new LinkedHashMap<>();

        nameToAgeMap.put("Bob", 30);
        nameToAgeMap.put("Alice", 25);
        nameToAgeMap.put("Charlie", 28);
        nameToAgeMap.put("Bob", 35); // Duplicate key, value will be updated

        System.out.println("Size: " + nameToAgeMap.size());
        System.out.println("LinkedHashMap: " + nameToAgeMap);

        System.out.println("Iterating through LinkedHashMap:");
        for (Map.Entry<String, Integer> entry : nameToAgeMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    } // End of main method

} // End of LinkedHashMapExample
