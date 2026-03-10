import java.util.Scanner;

public class LibraryTest {
    public static void main(String[] args) {
        Library library = new Library();
        LibraryBook book1 = new LibraryBook("Book 1", "Author 1", "Publisher 1", 2001);
        book1.write("This is a book");
        System.out.println(book1.read());
        book1.write(" again");
        LibraryBook book2 = new LibraryBook("Book 2", "Author 2", "Publisher 2", 2002);
        book2.write("This is another book");
        library.addBook(book1);
        library.addBook(book2);

        library.readAllBooks();

        System.out.println(library.getBooks());
        library.returnBook(book1);
        System.out.println(library.getBooks());

        System.out.println("Choose an action:\n1. Create a book\n2. List all books\n3. Borrow a book\n4. Return a book\n");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Book name: ");
                String title = input.nextLine();
                System.out.print("Author: ");
                String author = input.nextLine();
                System.out.print("Publisher: ");
                String publisher = input.nextLine();
                System.out.print("Publication year: ");
                int year = input.nextInt();
                System.out.println("Book content: ");
                String content = input.nextLine();
                LibraryBook book = new LibraryBook(title, author, publisher, year);
                book.write(content);
                library.addBook(book);
        }
    }
}
