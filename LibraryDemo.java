import java.util.ArrayList;

abstract class Person {
    private int id;
    private String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    abstract void performRole();

    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

class Student extends Person {
    private String course;

    Student(int id, String name, String course) {
        super(id, name);
        this.course = course;
    }

    @Override
    void performRole() {
        System.out.println("Role: Student can borrow books.");
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Course: " + course);
    }
}

class Librarian extends Person {

    Librarian(int id, String name) {
        super(id, name);
    }

    @Override
    void performRole() {
        System.out.println("Role: Librarian manages the library.");
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Role: Librarian");
    }
}

class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean available;

    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + available);
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    // Add Book
    void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    // Search Book
    void searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Book Found:");
                book.displayBook();
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Issue Book
    void issueBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {

                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("Book issued successfully.");
                } else {
                    System.out.println("Book is already issued.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Return Book
    void returnBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {

                book.setAvailable(true);
                System.out.println("Book returned successfully.");

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Display Available Books
    void displayAvailableBooks() {
        System.out.println("\nAvailable Books:");

        for (Book book : books) {
            if (book.isAvailable()) {
                book.displayBook();
                System.out.println();
            }
        }
    }
}

public class LibraryDemo {
    public static void main(String[] args) {

        Library library = new Library();

        // Creating books
        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum");
        Book b3 = new Book(103, "Data Structures", "Mark Allen");

        // Adding books
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        // Creating users
        Student student = new Student(1, "Spoorthi", "CSBS");
        Librarian librarian = new Librarian(2, "Anita");

        System.out.println("\nStudent Details:");
        student.displayDetails();
        student.performRole();

        System.out.println("\nLibrarian Details:");
        librarian.displayDetails();
        librarian.performRole();

        // Search book
        System.out.println("\nSearching Book:");
        library.searchBook("Java Programming");

        // Display available books
        library.displayAvailableBooks();

        // Issue book
        System.out.println("\nIssuing Book:");
        library.issueBook(101);

        // Display available books
        library.displayAvailableBooks();

        // Return book
        System.out.println("\nReturning Book:");
        library.returnBook(101);

        // Display available books
        library.displayAvailableBooks();
    }
}