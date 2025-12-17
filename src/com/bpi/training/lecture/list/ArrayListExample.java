package com.bpi.training.lecture.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListExample {

    public static void main(String[] args) {

        List<String> studentsList = new ArrayList<>();

    	//List<String> studentsList = Arrays.asList("Alice", "Bob", "Charlie");
    	    
        studentsList.add("Charlie");
        studentsList.add("Bob");
        studentsList.add("Alice");

        System.out.println("Iterating through the List:");
        for (int i = 0; i < studentsList.size(); i++) {
            System.out.println(studentsList.get(i));
        }

    } // End of main method

} //End of ArrayListExample class
