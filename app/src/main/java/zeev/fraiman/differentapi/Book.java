package zeev.fraiman.differentapi;

public class Book {
    private final String title;
    private final String author;
    private final String readUrl;

    public Book(String title, String author, String readUrl) {
        this.title = title;
        this.author = author;
        this.readUrl = readUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getReadUrl() {
        return readUrl;
    }
}
