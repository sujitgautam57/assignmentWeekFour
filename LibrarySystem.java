class LibraryItem {
    String title;
    String author;
    int id;

    LibraryItem(String title, String author, int id) {
        this.title = title;
        this.author = author;
        this.id = id;
    }

    void getInfo() {
        System.out.println("Title: " + title + ", Author: " + author + ", ID: " + id);
    }
}

class Book extends LibraryItem {
    String genre;

    Book(String title, String author, int id, String genre) {
        super(title, author, id);
        this.genre = genre;
    }

    void getInfo() {
        System.out.println("Book - Title: " + title + ", Author: " + author + ", ID: " + id + ", Genre: " + genre);
    }
}

class Magazine extends LibraryItem {
    String publicationFrequency;

    Magazine(String title, String author, int id, String publicationFrequency) {
        super(title, author, id);
        this.publicationFrequency = publicationFrequency;
    }

    void getInfo() {
        System.out.println("Magazine - Title: " + title + ", Author: " + author + ", ID: " + id + ", Frequency: " + publicationFrequency);
    }
}

class Newspaper extends LibraryItem {
    int issueNumber;

    Newspaper(String title, String author, int id, int issueNumber) {
        super(title, author, id);
        this.issueNumber = issueNumber;
    }

    void getInfo() {
        System.out.println("Newspaper - Title: " + title + ", Author: " + author + ", ID: " + id + ", Issue No: " + issueNumber);
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        LibraryItem[] catalog = new LibraryItem[3];
        catalog[0] = new Book("The Alchemist", "Paulo Coelho", 1, "Fiction");
        catalog[1] = new Magazine("National Geographic", "Various", 2, "Monthly");
        catalog[2] = new Newspaper("The Kathmandu Post", "Various", 3, 245);

        for (int i = 0; i < catalog.length; i++) {
            catalog[i].getInfo();
        }
    }
}
