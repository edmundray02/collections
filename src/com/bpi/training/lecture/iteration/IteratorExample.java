package com.bpi.training.lecture.iteration;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class IteratorExample {

    public static void main(String[] args) {
        Set<String> students = new HashSet<>();
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");

        Iterator<String> it = students.iterator();
        while (it.hasNext()) {
            String student = it.next();
            System.out.println(student);
        }
    }
}
