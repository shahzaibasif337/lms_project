import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// TASK 2: Edge-case / boundary tests using assertThrows
class LibraryServiceEdgeCaseTest {

    private LibraryService service;

    @BeforeEach
    void setUp() {
        service = new LibraryService();
    }

    @Test
    void issueNonExistentBookThrowsBookNotFound() {
        assertThrows(BookNotFoundException.class, () -> service.issueBook("X999"));
    }

    @Test
    void issueBookWithZeroCopiesThrowsNoCopiesAvailable() {
        service.addBook("B002", "Refactoring", 0);
        assertThrows(NoCopiesAvailableException.class, () -> service.issueBook("B001"));
    }

    @Test
    void issueLastCopyThenIssueAgainThrows() {
        service.addBook("B003", "Algorithms", 1);
        service.issueBook("B003");                       // last copy issued
        assertEquals(0, service.getCopies("B003"));
        assertThrows(NoCopiesAvailableException.class, () -> service.issueBook("B003"));
    }

    @Test
    void returnNonExistentBookThrowsBookNotFound() {
        assertThrows(BookNotFoundException.class, () -> service.returnBook("X999"));
    }

    @Test
    void addBookWithNegativeCopiesThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> service.addBook("B004", "Bad Book", -1));
    }

    @Test
    void addBookWithBlankIdThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> service.addBook("  ", "No Id", 2));
    }

    @Test
    void addExistingBookIncreasesCopies() {
        service.addBook("B005", "Design Patterns", 2);
        service.addBook("B005", "Design Patterns", 3);
        assertEquals(5, service.getCopies("B005"));
    }
}