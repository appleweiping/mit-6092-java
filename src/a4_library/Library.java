/*
 * MIT 6.092 - Assignment 4: Library (Step Two)
 *
 * Represents a library that manages a collection of Book objects. The main()
 * method is the one provided by the assignment and must NOT be modified; all
 * the member variables and methods it uses are implemented below.
 *
 * All libraries share the same opening hours (9 AM to 5 PM), so
 * printOpeningHours() is a static method. Each library has its own address and
 * book collection, so those are instance members.
 *
 * Expected output (matches the assignment specification):
 *   Library hours:
 *   Libraries are open daily from 9am to 5pm.
 *
 *   Library addresses:
 *   10 Main St.
 *   228 Liberty St.
 *
 *   Borrowing The Lord of the Rings:
 *   You successfully borrowed The Lord of the Rings
 *   Sorry, this book is already borrowed.
 *   Sorry, this book is not in our catalog.
 *
 *   Books available in the first library:
 *   The Da Vinci Code
 *   Le Petit Prince
 *   A Tale of Two Cities
 *
 *   Books available in the second library:
 *   No book in catalog
 *
 *   Returning The Lord of the Rings:
 *   You successfully returned The Lord of the Rings
 *
 *   Books available in the first library:
 *   The Da Vinci Code
 *   Le Petit Prince
 *   A Tale of Two Cities
 *   The Lord of the Rings
 */
public class Library {

    // Each library has an address and a collection of books.
    String address;
    Book[] books;
    int bookCount;

    /** Creates a new, empty library at the given address. */
    public Library(String libraryAddress) {
        address = libraryAddress;
        books = new Book[100];
        bookCount = 0;
    }

    /** Adds a book to this library's collection. */
    public void addBook(Book book) {
        books[bookCount] = book;
        bookCount++;
    }

    /** Prints the opening hours shared by all libraries (static). */
    public static void printOpeningHours() {
        System.out.println("Libraries are open daily from 9am to 5pm.");
    }

    /** Prints this library's address. */
    public void printAddress() {
        System.out.println(address);
    }

    /**
     * Attempts to borrow the book with the given title from this library.
     * Prints the appropriate message depending on whether the book exists and
     * whether it is already borrowed.
     */
    public void borrowBook(String bookTitle) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equals(bookTitle)) {
                if (books[i].isBorrowed()) {
                    System.out.println("Sorry, this book is already borrowed.");
                } else {
                    books[i].rented();
                    System.out.println("You successfully borrowed " + bookTitle);
                }
                return;
            }
        }
        System.out.println("Sorry, this book is not in our catalog.");
    }

    /**
     * Prints the titles of all books in this library that are not currently
     * borrowed. Prints "No book in catalog" if there are none available.
     */
    public void printAvailableBooks() {
        boolean anyAvailable = false;
        for (int i = 0; i < bookCount; i++) {
            if (!books[i].isBorrowed()) {
                System.out.println(books[i].getTitle());
                anyAvailable = true;
            }
        }
        if (!anyAvailable) {
            System.out.println("No book in catalog");
        }
    }

    /** Returns the book with the given title to this library. */
    public void returnBook(String bookTitle) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equals(bookTitle)) {
                books[i].returned();
                System.out.println("You successfully returned " + bookTitle);
                return;
            }
        }
        System.out.println("Sorry, this book is not in our catalog.");
    }

    public static void main(String[] args) {
        // Create two libraries
        Library firstLibrary = new Library("10 Main St.");
        Library secondLibrary = new Library("228 Liberty St.");

        // Add four books to the first library
        firstLibrary.addBook(new Book("The Da Vinci Code"));
        firstLibrary.addBook(new Book("Le Petit Prince"));
        firstLibrary.addBook(new Book("A Tale of Two Cities"));
        firstLibrary.addBook(new Book("The Lord of the Rings"));

        // Print opening hours and the addresses
        System.out.println("Library hours:");
        printOpeningHours();
        System.out.println();

        System.out.println("Library addresses:");
        firstLibrary.printAddress();
        secondLibrary.printAddress();
        System.out.println();

        // Try to borrow The Lords of the Rings from both libraries
        System.out.println("Borrowing The Lord of the Rings:");
        firstLibrary.borrowBook("The Lord of the Rings");
        firstLibrary.borrowBook("The Lord of the Rings");
        secondLibrary.borrowBook("The Lord of the Rings");
        System.out.println();

        // Print the titles of all available books from both libraries
        System.out.println("Books available in the first library:");
        firstLibrary.printAvailableBooks();
        System.out.println();
        System.out.println("Books available in the second library:");
        secondLibrary.printAvailableBooks();
        System.out.println();

        // Return The Lords of the Rings to the first library
        System.out.println("Returning The Lord of the Rings:");
        firstLibrary.returnBook("The Lord of the Rings");
        System.out.println();

        // Print the titles of available from the first library
        System.out.println("Books available in the first library:");
        firstLibrary.printAvailableBooks();
    }
}
