class LibraryItem {
    protected String title;
    protected String author;
    protected String id;
    
    public LibraryItem(String title, String author, String id) {
        this.title = title;
        this.author = author;
        this.id = id;
    }
    
    public void getInfo() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

class Book extends LibraryItem {
    private int pages;
    private String genre;
    
    public Book(String title, String author, String id, int pages, String genre) {
        super(title, author, id);
        this.pages = pages;
        this.genre = genre;
    }
    
    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Type: Book");
        System.out.println("Pages: " + pages);
        System.out.println("Genre: " + genre);
    }
}

class Magazine extends LibraryItem {
    private int issueNumber;
    private String publicationFrequency;
    
    public Magazine(String title, String author, String id, int issueNumber, String publicationFrequency) {
        super(title, author, id);
        this.issueNumber = issueNumber;
        this.publicationFrequency = publicationFrequency;
    }
    
    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Type: Magazine");
        System.out.println("Issue #: " + issueNumber);
        System.out.println("Frequency: " + publicationFrequency);
    }
}

class Newspaper extends LibraryItem {
    private String publicationDate;
    private String edition;
    
    public Newspaper(String title, String author, String id, String publicationDate, String edition) {
        super(title, author, id);
        this.publicationDate = publicationDate;
        this.edition = edition;
    }
    
    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Type: Newspaper");
        System.out.println("Date: " + publicationDate);
        System.out.println("Edition: " + edition);
    }
}
public class LibrarySystem {
    public static void main(String[] args) {
        LibraryItem[] items = {
            new Book("The Great Gatsby", "F. Scott Fitzgerald", "B001", 180, "Classic"),
            new Magazine("National Geographic", "Various", "M002", 125, "Monthly"),
            new Newspaper("The Daily Times", "Editorial Team", "N003", "2024-01-15", "Morning")
        };
        
        System.out.println("Library Catalog:\n");
        for (LibraryItem item : items) {
            item.getInfo();
           
        }
    }
}