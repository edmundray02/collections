package com.bpi.training.lecture.iteration;

import java.util.LinkedList;
import java.util.List;

public class EnhancedForLoopRemoveExample {

    public static void main(String[] args) {
        List<String> names = new LinkedList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        for (String name : names) {
            names.remove("Bob");
            System.out.println(name);
        }
    }
}
