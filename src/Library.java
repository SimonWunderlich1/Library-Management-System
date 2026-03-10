import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Library {
    private HashMap<LibraryBook, Boolean> books;
    public Library() {
        books = new HashMap<>();
    }
    public HashMap<LibraryBook, Boolean> getBooks() {
        return books;
    }
    public LibraryBook getBook(String title, String author) {
        for (LibraryBook book : books.keySet()) {
            if (book.getTitle().equals(title) && book.getAuthor().equals(author)) {
                return book;
            }
        }
        return null;
    }
    public void returnBook(LibraryBook book) {
        if (books.containsKey(book)) {
            if (books.get(book)) {
                books.put(book, false);
            }
            else {
                System.out.println("Book has already been returned.");
            }
        }
        else {
            System.out.println("Book does not exist.");
        }
    }
    public void borrowBook(LibraryBook book) {
        if (books.containsKey(book)) {
            if (!books.get(book)) {
                books.put(book, true);
            }
            else {
                System.out.println("Book has already been borrowed.");
            }
        }
        else {
            System.out.println("Book does not exist.");
        }
    }
    public void addBook(LibraryBook book) {
        if (books.containsKey(book)) {
            System.out.println("Book has already been added.");
            return;
        }
        books.put(book, false);
    }
    public void readAllBooks() {
        for (Map.Entry<LibraryBook, Boolean> entry : books.entrySet()) {
            System.out.println(entry.getKey().read());
        }
    }
}
