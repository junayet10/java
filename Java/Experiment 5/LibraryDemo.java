class LibraryBook {
    String title;
    String author;

    LibraryBook(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        LibraryBook b = new LibraryBook("Java Programming", "Herbert Schildt");
        b.display();
    }
}