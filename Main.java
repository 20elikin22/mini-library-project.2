class LibraryItem {

    protected String title; 

    LibraryItem(String title) {
        this.title = title; 
        System.out.println("LibraryItem constructor running...");
    }

    void showItem() {
        System.out.println("Item Title: " + title);
    }

    static void libraryInfo() {
        System.out.println("General Library Info");
    }

    final void rules() {
        System.out.println("Library rule: return books on time");
    }
}

class Book extends LibraryItem {

    protected String author;

    Book(String title, String author) {
        super(title);
        this.author = author;
    }

    @Override
    void showItem() {
        System.out.println("Book Title: " + super.title);
        System.out.println("Author: " + this.author);
    }

    static void libraryInfo() {
        System.out.println("Book section info");
    }
}

class EBook extends Book {

    double fileSize;

    EBook(String title, String author, double fileSize) {
        super(title, author);
        this.fileSize = fileSize;
    }

    @Override
    void showItem() {
        super.showItem();
        System.out.println("File Size: " + fileSize + "MB");
    }
}

class Magazine extends LibraryItem {

    String month;

    Magazine(String title, String month) {
        super(title);
        this.month = month;
    }

    @Override
    void showItem() {
        System.out.println("Magazine: " + title);
        System.out.println("Month: " + month);
    }
}

final class LibraryHelper {

    void helperMessage() {
        System.out.println("Helper class active");
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println("starting library thingy...");

        Book b1 = new Book("Java Basics", "John Smith");

        EBook eb1 = new EBook("Advanced Java", "Mike Ross", 15.7);

        Magazine m1 = new Magazine("Tech Monthly", "May");

        b1.showItem();
        System.out.println("----------------");

        eb1.showItem();
        System.out.println("----------------");

        m1.showItem();
        System.out.println("----------------");

        LibraryItem.libraryInfo();
        Book.libraryInfo();

        System.out.println("----------------");

        b1.rules();

        LibraryHelper h1 = new LibraryHelper();
        h1.helperMessage();

        System.out.println("done maybe lol");
    }
}
