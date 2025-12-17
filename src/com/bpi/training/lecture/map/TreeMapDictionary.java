package com.bpi.training.lecture.map;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapDictionary {

    public static void main(String[] args) {
    	
        // Create a TreeMap to act as a dictionary (key: word, value: definition)
        Map<String, String> dictionaryMap = new TreeMap<>();

        // Add some words and their definitions
        dictionaryMap.put("apple", "A round fruit with red or green skin and a whitish interior.");
        dictionaryMap.put("banana", "A long, curved fruit with a yellow skin and soft, sweet, white flesh inside.");
        dictionaryMap.put("cherry", "A small, round fruit that is typically red or black.");
        dictionaryMap.put("dog", "A domesticated carnivorous mammal with a keen sense of smell and a barking sound.");
        dictionaryMap.put("elephant", "A large herbivorous mammal with a trunk and tusks.");

        // Print all the words and their definitions
        System.out.println("Dictionary entries (sorted by word):");
        for (Map.Entry<String, String> entry : dictionaryMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Search for a specific word
        String wordToSearch = "banana";
        if (dictionaryMap.containsKey(wordToSearch)) {
            System.out.println("\nDefinition of " + wordToSearch + ": " + dictionaryMap.get(wordToSearch));
        } else {
            System.out.println("\nThe word \"" + wordToSearch + "\" is not in the dictionary.");
        }

        // Remove a word from the dictionary
        dictionaryMap.remove("dog");
        
        System.out.println("\nAfter removing 'dog':");
        for (Map.Entry<String, String> entry : dictionaryMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    } // End of main method
    
} // End of TreeMapDictionary class
