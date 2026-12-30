import java.util.*;
public class Main {

    public static void main(String[] args) {

        // Create Author objects
        Author author1 = new Author("George Orwell", 9);
        Author author2 = new Author("J.K. Rowling", 7);
        Author author3 = new Author("R.K. Narayan", 15);

        // Create Book objects
        Book book1 = new Book("1984", author1, 1949);
        Book book2 = new Book("Harry Potter", author2, 1997);
        Book book3 = new Book("Malgudi Days", author3, 1943);

        // Create Library object
        Library library = new Library(10);

        // Operation 1: Add books
        System.out.println("1. ADDING BOOKS");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Operation 2: Display all books
        System.out.println("\n2. DISPLAY ALL BOOKS");
        library.displayAllBooks();

        // Operation 3: Borrow a book
        System.out.println("\n3. BORROWING A BOOK");
        library.borrowBook("1984");

        // Operation 4: Search book by title
        System.out.println("\n4. SEARCH BY TITLE");
        library.searchByTitle("1984");

        // Operation 5: Search books by author
        System.out.println("\n5. SEARCH BY AUTHOR");
        library.searchByAuthor("J.K. Rowling");

        // Operation 6: Return a book
        System.out.println("\n6. RETURNING A BOOK");
        library.returnBook("1984");

        // Operation 7: Display author biography
        System.out.println("\n7. AUTHOR BIOGRAPHY");
        author1.displayBio();

        // Final library status
        System.out.println("\n8. FINAL LIBRARY STATUS");
        library.displayAllBooks();
    }
}
