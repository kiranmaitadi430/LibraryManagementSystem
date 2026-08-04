package com.lms;

import java.util.Scanner;

import com.lms.Book;
import com.lms.Library;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {

            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Book Title: ");
                String title = sc.nextLine();

                System.out.print("Enter Author Name: ");
                String author = sc.nextLine();

                Book book = new Book(id, title, author);
                library.addBook(book);
                break;

            case 2:
                library.viewBooks();
                break;

            case 3:
                System.out.print("Enter Book ID to Search: ");
                id = sc.nextInt();

                Book searchedBook = library.searchBook(id);

                if (searchedBook != null) {
                    System.out.println("\nBook Found");
                    System.out.println(searchedBook);
                } else {
                    System.out.println("Book not found.");
                }
                break;

            case 4:
                System.out.print("Enter Book ID to Issue: ");
                id = sc.nextInt();
                library.issueBook(id);
                break;

            case 5:
                System.out.print("Enter Book ID to Return: ");
                id = sc.nextInt();
                library.returnBook(id);
                break;

            case 6:
                System.out.print("Enter Book ID to Delete: ");
                id = sc.nextInt();
                library.deleteBook(id);
                break;

            case 7:
                System.out.println("Thank you for using Library Management System.");
                sc.close();
                System.exit(0);
                break;

            default:
                System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}