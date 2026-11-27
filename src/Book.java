package library;

public class Book {
    private final String isbn;
    private String title;
    private String author;
    private boolean available;

    public Book(String isbn, String title, String author) {
        if (isbn == null || isbn.isBlank() || title == null || title.isBlank()
                || author == null || author.isBlank()) {
            throw new IllegalArgumentException("Book fields cannot be empty.");
        }
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be empty.");
        this.title = title;
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Author cannot be empty.");
        this.author = author;
    }

    public void borrow() {
        if (!available) throw new IllegalStateException("Book is already borrowed.");
        available = false;
    }

    public void returnBook() { available = true; }

    @Override
    public String toString() {
        return isbn + " | " + title + " | " + author + " | " + (available ? "Available" : "Borrowed");
    }
}
