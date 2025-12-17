package com.bpi.training.lecture.map;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {

    public static void main(String[] args) {

    	TreeMap<String, Integer> nameToAgeMap = new TreeMap<>();

    	nameToAgeMap.put("Yexel", 22);
        nameToAgeMap.put("Bob", 30);
        nameToAgeMap.put("Alice", 25);
        nameToAgeMap.put("Charlie", 28);
        nameToAgeMap.put("Zara", 22);
        nameToAgeMap.put("Bob", 35); // Duplicate key, value will be updated

        System.out.println(nameToAgeMap.firstKey());
        System.out.println(nameToAgeMap.lastKey());
                
//        System.out.println("Size: " + nameToAgeMap.size());
//        System.out.println("TreeMap: " + nameToAgeMap);
//
        System.out.println("Iterating through TreeMap:");
        for (Map.Entry<String, Integer> entry : nameToAgeMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    } // End of main method

} // End of TreeMapExample
