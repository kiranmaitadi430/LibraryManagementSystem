package com.lms;

import java.util.ArrayList;

import com.lms.Book;

public class Library {

    // ArrayList to store books
    private ArrayList<Book> books = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // View All Books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        System.out.println("\n===== BOOK LIST =====");

        for (Book book : books) {
            System.out.println(book);
            System.out.println("----------------------");
        }
    }

    // Search Book by ID
    public Book searchBook(int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    // Issue Book
    public void issueBook(int id) {

        Book book = searchBook(id);

        if (book == null) {
            System.out.println("Book not found.");
        } else if (book.isIssued()) {
            System.out.println("Book is already issued.");
        } else {
            book.setIssued(true);
            System.out.println("Book issued successfully.");
        }
    }

    // Return Book
    public void returnBook(int id) {

        Book book = searchBook(id);

        if (book == null) {
            System.out.println("Book not found.");
        } else if (!book.isIssued()) {
            System.out.println("Book is already available.");
        } else {
            book.setIssued(false);
            System.out.println("Book returned successfully.");
        }
    }

    // Delete Book
    public void deleteBook(int id) {

        Book book = searchBook(id);

        if (book == null) {
            System.out.println("Book not found.");
        } else {
            books.remove(book);
            System.out.println("Book deleted successfully.");
        }
    }
}