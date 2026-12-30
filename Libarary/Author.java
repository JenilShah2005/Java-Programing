import java.util.*;
public class Author {

    private String name;
    private int numberOfBooksWritten;

    public Author(String name, int numberOfBooksWritten) {
        this.name = name;
        this.numberOfBooksWritten = numberOfBooksWritten;
    }

    public void displayBio() {
        System.out.println("Author Name: " + name);
        System.out.println("Books Written: " + numberOfBooksWritten);
    }

    public String getName() {
        return name;
    }
}
