package com.bpi.training.lecture.functionalinterface.collection;

import java.util.Arrays;
import java.util.List;

public class ForEachLambdaExample {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        names.forEach(name -> System.out.println(name));
    }

} // End of ForEachLambdaExample class
