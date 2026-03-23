package com.yurii.pavlenko;

/**
 * Represents a book with immutable attributes.
 */
public class Book {
    private final String bookTitle;
    private final int pageCount;

    /**
     * Private constructor used only by the Builder.
     */
    private Book(Builder builder) {
        this.bookTitle = builder.bookTitle;
        this.pageCount = builder.pageCount;
    }

    @Override
    public String toString() {
        return "Book: " + bookTitle + ", " + pageCount + " pages.";
    }

    /**
     * Static nested class providing a fluent API for Book construction.
     */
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

        /**
         * Assembles and returns the final Book instance.
         */
        public Book build() {
            return new Book(this);
        }
    }
}