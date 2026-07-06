/*
 * MIT 6.092 - Assignment 4: Library (Step One)
 *
 * Models a book that can be borrowed and returned.
 *
 * Note on the official skeleton: the provided Book skeleton declared a method
 * named borrowed(), but the provided main() calls example.rented(). We keep the
 * provided main() intact and name the "mark as rented" method rented() so the
 * code compiles and runs exactly as the skeleton's main uses it.
 *
 * Expected output when run:
 *   Title (should be The Da Vinci Code): The Da Vinci Code
 *   Borrowed? (should be false): false
 *   Borrowed? (should be true): true
 *   Borrowed? (should be false): false
 */
public class Book {

    String title;
    boolean borrowed;

    // Creates a new Book
    public Book(String bookTitle) {
        title = bookTitle;
        borrowed = false;
    }

    // Marks the book as rented
    public void rented() {
        borrowed = true;
    }

    // Marks the book as not rented
    public void returned() {
        borrowed = false;
    }

    // Returns true if the book is rented, false otherwise
    public boolean isBorrowed() {
        return borrowed;
    }

    // Returns the title of the book
    public String getTitle() {
        return title;
    }

    public static void main(String[] arguments) {
        // Small test of the Book class
        Book example = new Book("The Da Vinci Code");
        System.out.println("Title (should be The Da Vinci Code): " + example.getTitle());
        System.out.println("Borrowed? (should be false): " + example.isBorrowed());
        example.rented();
        System.out.println("Borrowed? (should be true): " + example.isBorrowed());
        example.returned();
        System.out.println("Borrowed? (should be false): " + example.isBorrowed());
    }
}
