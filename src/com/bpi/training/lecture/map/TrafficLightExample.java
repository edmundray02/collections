package com.bpi.training.lecture.map;

import java.util.EnumMap;

public class TrafficLightExample {

    public static void main(String[] args) {
    	
        // Create an EnumMap with TrafficLight enum as the key and Integer (duration) as the value
        EnumMap<TrafficLight, Integer> lightDurationsMap = new EnumMap<>(TrafficLight.class);

        // Add traffic light colors with their corresponding durations in seconds
        lightDurationsMap.put(TrafficLight.RED, 60);      // Red light lasts for 60 seconds
        lightDurationsMap.put(TrafficLight.YELLOW, 5);    // Yellow light lasts for 5 seconds
        lightDurationsMap.put(TrafficLight.GREEN, 45);    // Green light lasts for 45 seconds

        // Print the duration of each light
        System.out.println("Traffic light durations:");
        for (TrafficLight light : TrafficLight.values()) {
            System.out.println(light + " light lasts for " + lightDurationsMap.get(light) + " seconds.");
        }

        // Example: Retrieve the duration for the GREEN light
        System.out.println("\nThe GREEN light lasts for " + lightDurationsMap.get(TrafficLight.GREEN) + " seconds.");
        
        // Example: Remove a light (YELLOW)
        lightDurationsMap.remove(TrafficLight.YELLOW);
        
        System.out.println("\nAfter removing YELLOW light:");
        for (TrafficLight light : TrafficLight.values()) {
            if (lightDurationsMap.containsKey(light)) {
                System.out.println(light + " light lasts for " + lightDurationsMap.get(light) + " seconds.");
            }
        }
        
    } // End of main method
    
} // End of TrafficLightExample
