package com.yurii.pavlenko;

/**
 * Entry point to demonstrate the Builder pattern in action.
 */
public class PublishingApp {

    public static void main(String[] args) {
        // Constructing the object using method chaining
        Book book = new Book.Builder()
                .setTitle("Java Basics")
                .setPages(500)
                .build();

        // Output the result using the overridden toString() method
        System.out.println(book);
    }
}