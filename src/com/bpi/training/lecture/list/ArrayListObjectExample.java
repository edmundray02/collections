package com.bpi.training.lecture.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListObjectExample {
	
    public static void main(String[] args) {

        List<Student> studentsList = new ArrayList<>();

        studentsList.add(new Student("Alice", 20));
        studentsList.add(new Student("Bob", 25));
        studentsList.add(new Student("Charlie", 30));
        
        System.out.println("Iterating through the List:");
        for (int i = 0; i < studentsList.size(); i++) {
        	Student student = studentsList.get(i);
        	System.out.println("Student at index : " + i);
            System.out.println("Name: " + student.getName());
            System.out.println("Age : " + student.getAge());
            System.out.println("-----------");
        }

    } // End of main method

} // End of ArrayListObjectExample class
