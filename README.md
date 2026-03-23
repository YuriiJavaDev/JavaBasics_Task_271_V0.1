# Book Publishing: Builder Pattern (JavaBasics_Task_271_V0.1)

## 📖 Description
Constructing complex objects with multiple optional or required fields often leads to "telescoping constructors," which are hard to maintain. This project demonstrates the **Builder Pattern** implemented via a **Static Nested Class**. The `Builder` allows for step-by-step configuration of a `Book` object using a fluent API (method chaining). The final object is instantiated only when the `build()` method is called, ensuring that the `Book` remains immutable once created.

## 📋 Requirements Compliance
- **Static Nested Builder**: Encapsulated the construction logic within `Book.Builder`.
- **Private Constructor**: Prevented direct instantiation of `Book`, forcing the use of the Builder.
- **Fluent Interface**: Implemented setter methods that return `this` for chaining.
- **Object Assembly**: Used the `build()` method to transfer data from the builder to the final instance.

## 🚀 Architectural Stack
- Java 8+ (Static Nested Classes, Design Patterns, Fluent API)

## 🏗️ Implementation Details
- **Book**: The target class with private fields and a restricted constructor.
- **Builder**: The static nested class providing the assembly interface.
- **PublishingApp**: The entry point demonstrating the fluent creation of a book.

## 📋 Expected result
```text
Book: Java Basics, 500 pages.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_271/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── Book.java
    │                  └── PublishingApp.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class PublishingApp {

    public static void main(String[] args) {

        Book book = new Book.Builder()
                .setTitle("Java Basics")
                .setPages(500)
                .build();

        System.out.println(book);
    }
}
```
```java
package com.yurii.pavlenko;

public class Book {
    private final String bookTitle;
    private final int pageCount;

    private Book(Builder builder) {
        this.bookTitle = builder.bookTitle;
        this.pageCount = builder.pageCount;
    }

    @Override
    public String toString() {
        return "Book: " + bookTitle + ", " + pageCount + " pages.";
    }

    public static class Builder {
        private String bookTitle;
        private int pageCount;

        public Builder setTitle(String title) {
            this.bookTitle = title;
            return this;
        }

        public Builder setPages(int pages) {
            this.pageCount = pages;
            return this;
        }

        public Book build() {
            return new Book(this);
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
