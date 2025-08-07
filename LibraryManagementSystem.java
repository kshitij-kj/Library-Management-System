import java.util.ArrayList;
import java.util.Scanner;

// Book class
class Book {
    private int id;
    private String title;
    private boolean isIssued;

    public Book(int id, String title) {
        this.id = id;
        this.title = title;
        this.isIssued = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isIssued() { return isIssued; }

    public void issue() { isIssued = true; }
    public void returnBook() { isIssued = false; }

    public void display() {
        System.out.println("Book ID: " + id + " | Title: " + title + " | Status: " + (isIssued ? "Issued" : "Available"));
    }
}

// User class
class User {
    private int userId;
    private String name;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
}

// Library class
class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User registered: " + user.getName());
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            for (Book book : books) {
                book.display();
            }
        }
    }

    public void issueBook(int bookId, int userId) {
        Book bookToIssue = findBookById(bookId);
        if (bookToIssue == null) {
            System.out.println("Book not found.");
            return;
        }

        if (bookToIssue.isIssued()) {
            System.out.println("Book is already issued.");
        } else {
            bookToIssue.issue();
            System.out.println("Book issued to user ID " + userId);
        }
    }

    public void returnBook(int bookId) {
        Book bookToReturn = findBookById(bookId);
        if (bookToReturn == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!bookToReturn.isIssued()) {
            System.out.println("Book is not currently issued.");
        } else {
            bookToReturn.returnBook();
            System.out.println("Book returned successfully.");
        }
    }

    private Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id)
                return book;
        }
        return null;
    }
}

// Main Application
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        boolean running = true;

        System.out.println("===== Welcome to the Library Management System =====");

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Book");
            System.out.println("2. Register User");
            System.out.println("3. Display Books");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    library.addBook(new Book(id, title));
                }
                case 2 -> {
                    System.out.print("Enter User ID: ");
                    int userId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter User Name: ");
                    String name = scanner.nextLine();
                    library.addUser(new User(userId, name));
                }
                case 3 -> library.displayBooks();
                case 4 -> {
                    System.out.print("Enter Book ID to issue: ");
                    int bookId = scanner.nextInt();
                    System.out.print("Enter User ID: ");
                    int userId = scanner.nextInt();
                    library.issueBook(bookId, userId);
                }
                case 5 -> {
                    System.out.print("Enter Book ID to return: ");
                    int bookId = scanner.nextInt();
                    library.returnBook(bookId);
                }
                case 6 -> {
                    System.out.println("Exiting system. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
