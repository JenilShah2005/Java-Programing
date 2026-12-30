import java.util.*;
public class Library {

    private Book[] books;
    private int bookCount;

    // Constructor
    public Library(int capacity) {
        books = new Book[capacity];
        bookCount = 0;
    }

    // Add a book
    public void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;

            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full!");
        }
    }

    // Borrow a book using its title
    public void borrowBook(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {

                if (books[i].borrowBook()) {
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Book is already borrowed!");
                }
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Return a book using its title
    public void returnBook(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {

                if (books[i].returnBook()) {
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not borrowed!");
                }
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Search books by title
    public void searchByTitle(String title) {
        boolean found = false;

        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                books[i].displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found with this title.");
        }
    }

    // Search books by author
    public void searchByAuthor(String authorName) {
        boolean found = false;

        for (int i = 0; i < bookCount; i++) {
            if (books[i].getAuthor().getName()
                    .equalsIgnoreCase(authorName)) {

                books[i].displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for this author.");
        }
    }

    // Display all books
    public void displayAllBooks() {
        if (bookCount == 0) {
            System.out.println("Library is empty!");
            return;
        }

        for (int i = 0; i < bookCount; i++) {
            System.out.println("\n--------------------");
            books[i].displayDetails();
        }
    }
}
