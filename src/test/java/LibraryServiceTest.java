import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// TASK 1: Basic unit tests for addBook, issueBook, returnBook
class LibraryServiceTest {

    private LibraryService service;

    @BeforeEach
    void setUp() {
        service = new LibraryService();   // fresh service before every test
    }

    @Test
    void addBookStoresCopies() {
        service.addBook("B001", "Clean Code", 3);
        assertEquals(3, service.getCopies("B001"));
    }

    @Test
    void issueBookDecreasesCopiesByOne() {
        service.addBook("B001", "Clean Code", 3);
        service.issueBook("B001");
        assertEquals(1, service.getCopies("B001"));   // intentionally wrong (should be 2)
    }

    @Test
    void returnBookIncreasesCopiesByOne() {
        service.addBook("B001", "Clean Code", 3);
        service.issueBook("B001");
        service.returnBook("B001");
        assertEquals(3, service.getCopies("B001"));
    }
}