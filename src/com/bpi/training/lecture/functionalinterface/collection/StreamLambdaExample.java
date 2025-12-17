package com.bpi.training.lecture.functionalinterface.collection;

import java.util.Arrays;
import java.util.List;

public class StreamLambdaExample {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        // Stream with filter and forEach
        numbers.stream()
               .filter(n -> n % 2 == 0)
               .forEach(n -> System.out.println(n));

    } // End of main method

} // End of StreamLambdaExample class
