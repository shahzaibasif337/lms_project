// Custom exception: thrown when a book exists but has zero copies left
public class NoCopiesAvailableException extends RuntimeException {
    public NoCopiesAvailableException(String bookId) {
        super("No copies available for book: " + bookId);
    }
}