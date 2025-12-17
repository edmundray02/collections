package com.bpi.training.lecture.map;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {

    public static void main(String[] args) {

        Map<String, Integer> nameToAgeMap = new HashMap<>();

        nameToAgeMap.put("Alice", 25);
        nameToAgeMap.put("Bob", 30);
        nameToAgeMap.put("Charlie", 28);
        nameToAgeMap.put("Bob", 35);

        
        System.out.println("Size: " + nameToAgeMap.size());
//        System.out.println("HashMap: " + nameToAgeMap);
//
//        System.out.println("Iterating through HashMap:");
        for (Map.Entry<String, Integer> entry : nameToAgeMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

    } // End of main method

} // End of HashMapExample class
