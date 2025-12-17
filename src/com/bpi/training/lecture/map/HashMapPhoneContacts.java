package com.bpi.training.lecture.map;

import java.util.HashMap;
import java.util.Map;

public class HashMapPhoneContacts {
	
    public static void main(String[] args) {
    	
        // Create a HashMap to store contacts
        Map<String, String> contactsMap = new HashMap<>();

        // Add contacts to the HashMap
        contactsMap.put("Alice", "555-1234");
        contactsMap.put("Bob", "555-5678");
        contactsMap.put("Charlie", "555-8765");
        contactsMap.put("David", "555-4321");

        // Print all contacts
        System.out.println("Phone Contacts:");
        for (Map.Entry<String, String> entry : contactsMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Retrieve a contact by name
        String nameToSearch = "Bob";
        
        if (contactsMap.containsKey(nameToSearch)) {
            String phoneNumber = contactsMap.get(nameToSearch);
            System.out.println("\n" + nameToSearch + "'s phone number is: " + phoneNumber);
        } else {
            System.out.println("\nContact not found for " + nameToSearch);
        }

        // Removing a contact
        String nameToRemove = "David";
        
        if (contactsMap.containsKey(nameToRemove)) {
        	contactsMap.remove(nameToRemove);
            System.out.println("\nRemoved contact for " + nameToRemove);
        }

        // Print all contacts after removal
        System.out.println("\nUpdated Phone Contacts:");
        for (Map.Entry<String, String> entry : contactsMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
    } // End of main method
    
} // End of HashMapPhoneContacts

