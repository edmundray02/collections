package com.bpi.training.lecture.map;

import com.bpi.training.lecture.enums.Color;

import java.util.EnumMap;
import java.util.Map;

public class EnumMapColorExample {

    public static void main(String[] args) {

        Map<Color, String> colorToHexMap = new EnumMap<>(Color.class);

        colorToHexMap.put(Color.RED, "#FF0000");
        colorToHexMap.put(Color.GREEN, "#00FF00");
        colorToHexMap.put(Color.BLUE, "#0000FF");
        colorToHexMap.put(Color.YELLOW, "#FFFF00");
        colorToHexMap.put(Color.INDIGO, "#FFFF00");

        // Adding a duplicate key updates the value
        colorToHexMap.put(Color.GREEN, "#0F0F0F"); // Updated value

        System.out.println("Size: " + colorToHexMap.size());
        System.out.println("EnumMap: " + colorToHexMap);

        System.out.println("Iterating through EnumMap:");
        for (Map.Entry<Color, String> entry : colorToHexMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Add all enum constants with default values
        for (Color color : Color.values()) {
            colorToHexMap.putIfAbsent(color, "N/A");
        }

        System.out.println("EnumMap after filling missing colors: " + colorToHexMap);

    } // End of main method

} // End of EnumMapColorExample class