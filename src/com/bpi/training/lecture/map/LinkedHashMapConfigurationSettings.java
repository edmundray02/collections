package com.bpi.training.lecture.map;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapConfigurationSettings {
	
    public static void main(String[] args) {
    	
        // Create a LinkedHashMap to store configuration settings (key-value pairs)
        Map<String, String> settingsMap = new LinkedHashMap<>();

        // Add configuration settings (e.g., theme, language, etc.)
        settingsMap.put("theme", "dark");
        settingsMap.put("language", "English");
        settingsMap.put("timezone", "GMT+1");
        settingsMap.put("notifications", "enabled");
        settingsMap.put("autoUpdate", "disabled");

        // Print all configuration settings
        System.out.println("Configuration Settings:");
        for (Map.Entry<String, String> entry : settingsMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Retrieving a specific setting by key
        String settingKey = "language";
        
        if (settingsMap.containsKey(settingKey)) {
            System.out.println("\n" + settingKey + " setting: " + settingsMap.get(settingKey));
        } else {
            System.out.println("\nSetting not found for: " + settingKey);
        }

        // Modifying a setting (e.g., change theme)
        settingsMap.put("theme", "light");
        System.out.println("\nUpdated theme setting: " + settingsMap.get("theme"));

        // Removing a setting (e.g., remove autoUpdate)
        settingsMap.remove("autoUpdate");
        
        System.out.println("\nRemoved 'autoUpdate' setting.");

        // Print all settings after modification and removal
        System.out.println("\nUpdated Configuration Settings:");
        for (Map.Entry<String, String> entry : settingsMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
    } // End of main method
    
} // End of LinkedHashMapConfigurationSettings
