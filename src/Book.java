public class Book {
    private String id;
    private String title;
    private String author;
    private String isbn;

    public Book() {}

    public Book(String id, String title, String author, String isbn) {
        setId(id);
        setTitle(title);
        setAuthor(author);
        setIsbn(isbn);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) return;
        this.id = id.trim();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) return;
        this.title = title.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) return;
        this.author = author.trim();
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = (isbn == null || isbn.isBlank()) ? null : isbn.trim();
    }
}
