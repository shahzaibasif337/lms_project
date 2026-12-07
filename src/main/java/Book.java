public class Book {
    private final String id;
    private final String title;
    private int copies;

    public Book(String id, String title, int copies) {
        this.id = id;
        this.title = title;
        this.copies = copies;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getCopies() { return copies; }
    public void setCopies(int copies) { this.copies = copies; }
}