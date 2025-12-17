package com.bpi.training.lecture.generics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GenericsExample {

    public static void main(String[] args) {

        // Using Generics in Custom Class (Box)
        Box<String> toyBox = new Box<>();
        toyBox.setItem("Teddy Bear");
        System.out.println("Toy Box contains: " + toyBox.getItem());

        Box<Integer> numberBox = new Box<>();
        numberBox.setItem(42);
        System.out.println("Number Box contains: " + numberBox.getItem());

        Box<Book> bookBox = new Box<>();
        bookBox.setItem(new Book("Harry Potter", "J.K. Rowling"));
        System.out.println("Book Box contains: " + bookBox.getItem());

        // Using Generics with Collections

        // Generic List
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        System.out.println("\nFruits List:");
        for (String fruit : fruits) {
            System.out.println("- " + fruit);
        }

        // Generic List with custom objects
        List<Book> library = new ArrayList<>();
        library.add(new Book("The Hobbit", "J.R.R. Tolkien"));
        library.add(new Book("1984", "George Orwell"));
        library.add(new Book("The Alchemist", "Paulo Coelho"));

        System.out.println("\nLibrary Collection:");
        for (Book book : library) {
            System.out.println("- " + book);
        }

        // Generic Map
        Map<Integer, String> employeeMap = new HashMap<>();
        employeeMap.put(101, "Alice");
        employeeMap.put(102, "Bob");
        employeeMap.put(103, "Charlie");

        System.out.println("\nEmployee Map:");
        for (Map.Entry<Integer, String> entry : employeeMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Name: " + entry.getValue());
        }

        // Generic Map with custom object
        Map<Integer, Book> bookMap = new HashMap<>();
        bookMap.put(101, new Book("The Hobbit", "J.R.R. Tolkien"));
        bookMap.put(102, new Book("1984", "George Orwell"));
        bookMap.put(103, new Book("The Alchemist", "Paulo Coelho"));

        System.out.println("\nLibrary Collection Map:");
        
        for (Map.Entry<Integer, Book> entry : bookMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Book: " + entry.getValue());
        }
        
    } // End of main method
    
} //End of GenericsExample class
