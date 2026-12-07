// Custom exception: thrown when a book id is not in the catalogue
public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String bookId) {
        super("Book not found: " + bookId);
    }
}