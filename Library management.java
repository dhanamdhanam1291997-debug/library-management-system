import java.util.ArrayList;


class Book {
    private int bookId;
    private String title;
    private boolean available = true;

    Book(int bookId, String title) {
        this.bookId = bookId;
        this.title = title;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}


abstract class User {
    private String name;

    User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    abstract void displayRole();
}


class Student extends User {

    Student(String name) {
        super(name);
    }

    @Override
    void displayRole() {
        System.out.println("User Role: Student");
    }
}


class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
        System.out.println(book.getTitle() + " added successfully");
    }

    void borrowBook(int id) {
        for (Book book : books) {
            if (book.getBookId() == id && book.isAvailable()) {
                book.setAvailable(false);
                System.out.println(book.getTitle() + " borrowed successfully");
                return;
            }
        }
        System.out.println("Book is not available");
    }

    void returnBook(int id) {
        for (Book book : books) {
            if (book.getBookId() == id && !book.isAvailable()) {
                book.setAvailable(true);
                System.out.println(book.getTitle() + " returned successfully");
                return;
            }
        }
        System.out.println("Invalid book ID or book not borrowed");
    }
}


public class LibraryManagement {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book(101, "Java Programming");
        Book b2 = new Book(102, "Python Programming");

        Student s1 = new Student("Dhanam");

        s1.displayRole();
        System.out.println("Student Name: " + s1.getName());

        library.addBook(b1);
        library.addBook(b2);

        library.borrowBook(101);
        library.returnBook(101);
    }
}
