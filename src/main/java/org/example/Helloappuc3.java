package org.example;

public class Helloappuc3 {
    public static void main(String[] args) {

        // Default value
        String name = "World";

        // Check if command-line argument is given
        if (args.length > 0) {
            name = args[0];
        }

        // Display greeting
        System.out.println("Hello, " + name + "!");
    }
}
