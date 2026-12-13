package com.library.model;

public class Book extends LibraryItem implements Borrowable {

    private String author;
    private String genre;
    private String borrower;

    public Book(int id, String title, String author, int year, String genre) {
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrower = "";
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre is required.");
        }
        this.genre = genre;
    }

    public String getBorrower() {
        return borrower;
    }

    @Override
    public void borrow(String name) {
        if (isBorrowed()) {
            throw new IllegalStateException("Book is already borrowed.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name is required.");
        }
        borrower = name.trim();
    }

    @Override
    public void returnItem() {
        if (!isBorrowed()) {
            throw new IllegalStateException("Book is already available.");
        }

        borrower = "";
    }

    @Override
    public boolean isBorrowed() {
        return !borrower.isEmpty();
    }

    @Override
    public String getDetails() {
        return "Book: " + getTitle() + " | Author: " + author + " | Year: " + getYear() + " | Genre: " + genre;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}