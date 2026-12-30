import java.util.*;
public class Book {

    private String title;
    private Author author;
    private int publicationYear;
    private boolean available;

    // Constructor
    public Book(String title, Author author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
    }

    // Display book details
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author.getName());
        System.out.println("Publication Year: " + publicationYear);
        System.out.println("Availability: " +
                (available ? "Available" : "Borrowed"));
    }

    // Check book availability
    public boolean checkAvailability() {
        return available;
    }

    // Borrow book
    public boolean borrowBook() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    // Return book
    public boolean returnBook() {
        if (!available) {
            available = true;
            return true;
        }
        return false;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }
}
