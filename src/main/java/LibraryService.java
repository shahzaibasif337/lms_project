
import java.util.HashMap;
import java.util.Map;

public class LibraryService {
    private final Map<String, Book> catalogue = new HashMap<>();

    // Adds a new book, or adds copies if the book already exists
    public void addBook(String id, String title, int copies) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Book id must not be empty");
        }
        if (copies < 0) {
            throw new IllegalArgumentException("Copies must not be negative");
        }
        Book existing = catalogue.get(id);
        if (existing != null) {
            existing.setCopies(existing.getCopies() + copies);
        } else {
            catalogue.put(id, new Book(id, title, copies));
        }
    }

    // Issues one copy of the book
    public void issueBook(String id) {
        Book book = findBook(id);
        if (book.getCopies() == 0) {
            throw new NoCopiesAvailableException(id);
        }
        book.setCopies(book.getCopies() - 1);
    }

    // Returns one copy of the book
    public void returnBook(String id) {
        Book book = findBook(id);
        book.setCopies(book.getCopies() + 1);
    }

    public int getCopies(String id) {
        return findBook(id).getCopies();
    }

    private Book findBook(String id) {
        Book book = catalogue.get(id);
        if (book == null) {
            throw new BookNotFoundException(id);
        }
        return book;
    }
}