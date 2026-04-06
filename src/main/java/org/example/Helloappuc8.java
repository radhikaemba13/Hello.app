package org.example;



public class Helloappuc8 {

    public static void main(String[] args) {

        String names;

        // Check if any command-line arguments are provided
        if (args.length > 0) {
            // Join all names with comma and space
            names = String.join(", ", args);
        } else {
            // Default value
            names = "World";
        }

        // Display greeting message
        System.out.println("Hello, " + names + "!");
    }
}
