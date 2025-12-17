package com.bpi.training.lecture.set;

import com.bpi.training.lecture.enums.Color;

import java.util.EnumSet;
import java.util.Set;

public class EnumSetColorExample {

    public static void main(String[] args) {

        Set<Color> colors = EnumSet.of(Color.RED, Color.GREEN, Color.BLUE);

        // Adding a duplicate has no effect
        colors.add(Color.GREEN); // Ignored

        System.out.println("Size: " + colors.size());
        System.out.println("Colors in the EnumSet: " + colors);

        System.out.println("Removing RED from the EnumSet: " + colors.remove(Color.RED));
        System.out.println("After removing RED: " + colors);

        System.out.println("Iterating through the EnumSet:");
        for (Color color : colors) {
            System.out.println(color);
        }

        Set<Color> allColors = EnumSet.allOf(Color.class);
        System.out.println("All colors: " + allColors);

    } // End of main method

} //End of EnumSetColorExample class