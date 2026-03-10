public class LibraryBook {
    String title;
    String author;
    String publisher;
    int pubYear;
    String content = "";
    public LibraryBook(String title, String author, String publisher, int pubYear) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.pubYear = pubYear;
    }
    public void write(String content) {
        this.content += content;
    }
    public String read() {
        return content;
    }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public int getPubYear() { return pubYear; }

    @Override
    public String toString() {
        return title +  ", (" + author + ", " + publisher + ", " + pubYear + ")";
    }
}
