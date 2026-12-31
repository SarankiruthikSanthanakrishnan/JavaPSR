package Day15;

import java.util.Scanner;

/*
Question 1: Library Book Management System
Problem Statement:

A library wants to maintain a list of books available for borrowing. Each book is identified by a unique Book ID.

Develop a Java program using a Singly Linked List to perform the following operations:
1. Add a new book at the beginning of the list.
2. Add a new book at the end of the list.
3. Remove a book using its Book ID.
4. Search for a book using its Book ID and display its position.
5. Display all available books.
6. If the Book ID is not found during deletion or searching, display an appropriate message.
7. Handle the case when the list is empty.
Sample Input:
1. Add Book at Beginning
2. Add Book at End
3. Remove Book
4. Search Book
5. Display Books
6. Exit

Choice: 2
Book ID: 501

Choice: 2
Book ID: 502

Choice: 1
Book ID: 500

Choice: 2
Book ID: 503

Choice: 5

Choice: 4
Book ID: 502

Choice: 3
Book ID: 500

Choice: 5

Choice: 6


Expected Output:
Book Added Successfully
Book Added Successfully
Book Added Successfully
Book Added Successfully

Available Books:
500 -> 501 -> 502 -> 503 -> NULL

Book Found!
Position: 3

Book Removed Successfully

Updated Book List:
501 -> 502 -> 503 -> NULL
*/

class Node {
    int bookId;
    Node next;

    Node(int bookId) {
        this.bookId = bookId;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    void addAtBegin(int data) {
        Node newBook = new Node(data);
        newBook.next = head;
        head = newBook;
        System.out.println("Book Added Successfully");
    }

    void addAtEnd(int data) {
        Node newBook = new Node(data);

        if (head == null) {
            head = newBook;
            System.out.println("Book Added Successfully");
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newBook;
        System.out.println("Book Added Successfully");
    }

    void removeBook(int bookId) {
        if (head == null) {
            System.out.println("No books available.");
            return;
        }
        if (head.bookId == bookId) {
            head = head.next;
            System.out.println("Book Removed Successfully");
            displayBooks();
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.bookId != bookId) {
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("Book not found.");
        } else {
            temp.next = temp.next.next;
            System.out.println("Book Removed Successfully");
        }
    }

    void searchBook(int bookId) {
        if (head == null) {
            System.out.println("No books available.");
            return;
        }
        Node temp = head;
        int position = 1;
        while (temp != null) {
            if (temp.bookId == bookId) {
                System.out.println("Book Found!");
                System.out.println("Position: " + position);
                return;
            }
            temp = temp.next;
            position++;
        }
        System.out.println("Book not found.");

    }

    void displayBooks() {
        Node temp = head;
        if (temp == null) {
            System.out.println("No books available.");
            return;
        }
        while (temp != null) {
            System.out.print(temp.bookId + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

}

public class LibList {
    public static void main(String[] args) {
        LinkedList library = new LinkedList();
        Scanner sc = new Scanner(System.in);

        System.out.println("Library Book Management System");
        System.out.println("1. Add Book at Beginning");
        System.out.println("2. Add Book at End");
        System.out.println("3. Remove Book");
        System.out.println("4. Search Book");
        System.out.println("5. Display Books");
        System.out.println("6. Exit");

        System.out.println("Enter the Choice (1-6):");
        int choice = sc.nextInt();
        while (choice != 6) {
            switch (choice) {
                case 1:
                    System.out.println("Enter Book ID to add at beginning:");
                    int bookIdBegin = sc.nextInt();
                    library.addAtBegin(bookIdBegin);
                    break;
                case 2:
                    System.out.println("Enter Book ID to add at end:");
                    int bookIdEnd = sc.nextInt();
                    library.addAtEnd(bookIdEnd);
                    break;
                case 3:
                    System.out.println("Enter Book ID to remove:");
                    int bookIdRemove = sc.nextInt();
                    library.removeBook(bookIdRemove);
                    break;
                case 4:
                    System.out.println("Enter Book ID to search:");
                    int bookIdSearch = sc.nextInt();
                    library.searchBook(bookIdSearch);
                    break;
                case 5:
                    System.out.println("Available Books:");
                    library.displayBooks();
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
            System.out.println("Enter the Choice (1-6):");
            choice = sc.nextInt();
        }
        if (choice == 6) {
            System.out.println("Thankyou for using the Library Book Management System. Goodbye!");
        }

    }
}
